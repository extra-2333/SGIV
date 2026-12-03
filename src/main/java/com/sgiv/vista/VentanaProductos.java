package com.sgiv.vista;

import com.sgiv.controlador.ProductoControlador;
import com.sgiv.modelo.Categoria;
import com.sgiv.modelo.Producto;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import java.sql.SQLException;
import java.text.NumberFormat;
import java.util.Locale;

public class VentanaProductos extends HBox {

    private static final NumberFormat FORMATO_MONEDA = NumberFormat.getCurrencyInstance(new Locale("es", "CO"));

    private final ProductoControlador controlador = new ProductoControlador();
    private final ObservableList<Producto> productos = FXCollections.observableArrayList();
    private final TableView<Producto> tablaProductos = new TableView<>();
    private final TextField campoBusqueda = new TextField();

    private final TextField campoNombre = new TextField();
    private final ComboBox<Categoria> comboCategoria = new ComboBox<>();
    private final TextField campoPrecio = new TextField();
    private final TextArea campoDescripcion = new TextArea();
    private final CheckBox casillaActivo = new CheckBox("Producto activo");
    private final Label etiquetaMensaje = new Label();

    private Producto productoSeleccionado = new Producto();

    public VentanaProductos() {
        setSpacing(20);
        setPadding(new Insets(20));
        VBox listado = construirListado();
        HBox.setHgrow(listado, Priority.ALWAYS);
        getChildren().addAll(construirFormulario(), listado);
        cargarCategorias();
        consultarProductos();
        limpiarFormulario();
    }

    private VBox construirFormulario() {
        Label titulo = new Label("Datos del producto");
        titulo.getStyleClass().add("titulo-tarjeta");
        campoDescripcion.setPrefRowCount(3);
        campoDescripcion.setWrapText(true);
        comboCategoria.setMaxWidth(Double.MAX_VALUE);
        etiquetaMensaje.setWrapText(true);

        Button botonRegistrar = crearBoton("Registrar", "boton-principal", evento -> registrarProducto());
        Button botonActualizar = crearBoton("Actualizar", "boton-secundario", evento -> actualizarProducto());
        Button botonEliminar = crearBoton("Eliminar", "boton-peligro", evento -> eliminarProducto());
        Button botonLimpiar = crearBoton("Limpiar", "boton-secundario", evento -> limpiarFormulario());

        HBox filaUno = new HBox(8, botonRegistrar, botonActualizar);
        HBox filaDos = new HBox(8, botonEliminar, botonLimpiar);

        VBox formulario = new VBox(8,
                titulo,
                new Label("Nombre"), campoNombre,
                new Label("Categoría"), comboCategoria,
                new Label("Precio"), campoPrecio,
                new Label("Descripción"), campoDescripcion,
                casillaActivo, filaUno, filaDos, etiquetaMensaje);
        formulario.getStyleClass().add("tarjeta");
        formulario.setPrefWidth(320);
        formulario.setMinWidth(320);
        return formulario;
    }

    private VBox construirListado() {
        Label titulo = new Label("Catálogo de productos");
        titulo.getStyleClass().add("titulo-tarjeta");

        campoBusqueda.setPromptText("Buscar por nombre");
        campoBusqueda.textProperty().addListener((observable, anterior, nuevo) -> consultarProductos());

        TableColumn<Producto, String> columnaCodigo = new TableColumn<>("Código");
        columnaCodigo.setCellValueFactory(datos -> new SimpleStringProperty(String.valueOf(datos.getValue().getCodProducto())));
        columnaCodigo.setMinWidth(60);
        columnaCodigo.setMaxWidth(80);
        TableColumn<Producto, String> columnaNombre = new TableColumn<>("Nombre");
        columnaNombre.setCellValueFactory(datos -> new SimpleStringProperty(datos.getValue().getNombreProducto()));
        columnaNombre.setPrefWidth(220);
        TableColumn<Producto, String> columnaCategoria = new TableColumn<>("Categoría");
        columnaCategoria.setCellValueFactory(datos -> new SimpleStringProperty(datos.getValue().getCategoria().getNombreCategoria()));
        TableColumn<Producto, String> columnaPrecio = new TableColumn<>("Precio");
        columnaPrecio.setCellValueFactory(datos -> new SimpleStringProperty(FORMATO_MONEDA.format(datos.getValue().getPrecioProducto())));
        TableColumn<Producto, String> columnaEstado = new TableColumn<>("Estado");
        columnaEstado.setCellValueFactory(datos -> new SimpleStringProperty(datos.getValue().isEstadoProducto() ? "Activo" : "Inactivo"));

        tablaProductos.getColumns().addAll(columnaCodigo, columnaNombre, columnaCategoria, columnaPrecio, columnaEstado);
        tablaProductos.setItems(productos);
        tablaProductos.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tablaProductos.getSelectionModel().selectedItemProperty().addListener((observable, anterior, seleccionado) -> {
            if (seleccionado != null) {
                cargarEnFormulario(seleccionado);
            }
        });
        VBox.setVgrow(tablaProductos, Priority.ALWAYS);

        VBox listado = new VBox(12, titulo, campoBusqueda, tablaProductos);
        listado.getStyleClass().add("tarjeta");
        return listado;
    }

    private Button crearBoton(String texto, String estilo, javafx.event.EventHandler<javafx.event.ActionEvent> accion) {
        Button boton = new Button(texto);
        boton.getStyleClass().add(estilo);
        boton.setMinWidth(Region.USE_PREF_SIZE);
        boton.setOnAction(accion);
        return boton;
    }

    private void cargarCategorias() {
        try {
            comboCategoria.setItems(FXCollections.observableArrayList(controlador.listarCategorias()));
        } catch (SQLException e) {
            mostrarError("No se pudieron cargar las categorías: " + e.getMessage());
        }
    }

    private void consultarProductos() {
        try {
            productos.setAll(controlador.consultarProductos(campoBusqueda.getText()));
        } catch (SQLException e) {
            mostrarError("No se pudo consultar: " + e.getMessage());
        }
    }

    private void cargarEnFormulario(Producto producto) {
        productoSeleccionado = producto;
        campoNombre.setText(producto.getNombreProducto());
        campoPrecio.setText(producto.getPrecioProducto().toPlainString());
        campoDescripcion.setText(producto.getDescripcion());
        casillaActivo.setSelected(producto.isEstadoProducto());
        comboCategoria.getSelectionModel().select(comboCategoria.getItems().stream()
                .filter(categoria -> categoria.getCodCategoria() == producto.getCategoria().getCodCategoria())
                .findFirst().orElse(null));
    }

    private void limpiarFormulario() {
        productoSeleccionado = new Producto();
        tablaProductos.getSelectionModel().clearSelection();
        campoNombre.clear();
        campoPrecio.clear();
        campoDescripcion.clear();
        comboCategoria.getSelectionModel().clearSelection();
        casillaActivo.setSelected(true);
        etiquetaMensaje.setText("");
    }

    private void leerFormulario() {
        productoSeleccionado.setNombreProducto(campoNombre.getText());
        productoSeleccionado.setCategoria(comboCategoria.getValue());
        productoSeleccionado.setDescripcion(campoDescripcion.getText());
        productoSeleccionado.setEstadoProducto(casillaActivo.isSelected());
    }

    private void registrarProducto() {
        productoSeleccionado = new Producto();
        leerFormulario();
        try {
            controlador.registrarProducto(productoSeleccionado, campoPrecio.getText());
            consultarProductos();
            limpiarFormulario();
            mostrarExito("Producto registrado correctamente");
        } catch (IllegalArgumentException | SQLException e) {
            mostrarError(e.getMessage());
        }
    }

    private void actualizarProducto() {
        leerFormulario();
        try {
            controlador.actualizarProducto(productoSeleccionado, campoPrecio.getText());
            consultarProductos();
            limpiarFormulario();
            mostrarExito("Producto actualizado correctamente");
        } catch (IllegalArgumentException | SQLException e) {
            mostrarError(e.getMessage());
        }
    }

    private void eliminarProducto() {
        try {
            controlador.eliminarProducto(productoSeleccionado);
            consultarProductos();
            limpiarFormulario();
            mostrarExito("Producto eliminado correctamente");
        } catch (IllegalArgumentException | SQLException e) {
            mostrarError(e.getMessage());
        }
    }

    private void mostrarExito(String mensaje) {
        etiquetaMensaje.getStyleClass().setAll("mensaje-exito");
        etiquetaMensaje.setText(mensaje);
    }

    private void mostrarError(String mensaje) {
        etiquetaMensaje.getStyleClass().setAll("mensaje-error");
        etiquetaMensaje.setText(mensaje);
    }
}
