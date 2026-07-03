
import java.awt.Color;
import java.awt.Image;
import javax.swing.ImageIcon;
import java.util.Date;
import javax.swing.JOptionPane;
import java.util.ArrayList;

public class VistaLavAutos extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VistaLavAutos.class.getName());
    
    private ControladorCliente ctrlCliente = new ControladorCliente();
    private ControladorVehiculo ctrlVehiculo = new ControladorVehiculo();
    private ControladorServicio ctrlServicio = new ControladorServicio();
    private ControladorOrden ctrlOrden = new ControladorOrden();
    private java.time.LocalTime horaInicioServicios;
    
    public VistaLavAutos() {
        initComponents();
        ajustarImagen();
        
        txtIdCliente.setEditable(false);
        txtIdCliente.setText(String.valueOf(ctrlCliente.generarId()));
        txtIdCliente.setBackground(Color.LIGHT_GRAY);

        txtIdVehiculo.setEditable(false);
        txtIdVehiculo.setText(String.valueOf(ctrlVehiculo.generarId()));
        txtIdVehiculo.setBackground(Color.LIGHT_GRAY);
        
        TxtServicioID.setEditable(false);
        TxtServicioID.setText(String.valueOf(ctrlServicio.generarId()));
        TxtServicioID.setBackground(Color.LIGHT_GRAY);
        
        txtIdCliente0.setEditable(false);
        txtIdCliente0.setBackground(Color.LIGHT_GRAY);
        txtIdVehiculo0.setEditable(false);
        txtIdVehiculo0.setBackground(Color.LIGHT_GRAY);
        txtIdServicio0.setEditable(false);
        txtIdServicio0.setBackground(Color.LIGHT_GRAY);
        txtCostoF.setEditable(false);
        txtCostoF.setBackground(Color.LIGHT_GRAY);
        
        txtIdOrden.setEditable(false);
        txtIdOrden.setText(String.valueOf(ctrlOrden.generarId()));
        txtIdOrden.setBackground(Color.LIGHT_GRAY);

        ComboServicios.addItem("Lavado Básico");
        ComboServicios.addItem("Lavado Completo");
        ComboServicios.addItem("Encerado");
        ComboServicios.addItem("Lavado de Motor");
        ComboServicios.addItem("Limpieza Interior");
        ComboServicios.addItem("Pulido");
        ComboServicios.addItem("Lavado Premium");

        ListaServicios.setModel(new javax.swing.DefaultListModel<>());

        txtPrecio.setEditable(false);
        txtPrecio.setBackground(Color.LIGHT_GRAY);
        txtDuracion.setEditable(false);
        txtDuracion.setBackground(Color.LIGHT_GRAY);
        txtObservacion.setEditable(false);
        txtObservacion.setBackground(Color.LIGHT_GRAY);
        txtPaneObservacionesO.setText("");
    
        java.util.Date fechaActual = new java.util.Date();
        FechaI.setMinSelectableDate(fechaActual);
        FechaF.setMinSelectableDate(fechaActual);
        fechaReservacion.setMinSelectableDate(fechaActual);
        
        buttonGroup1.clearSelection();
        fechaReservacion.setEnabled(false);
 
        javax.swing.Timer contadorServicio = new javax.swing.Timer(60000, evt -> actualizarTabla());
        contadorServicio.setRepeats(true);
        contadorServicio.start();
        
        TablaClientes.setRowSorter(new javax.swing.table.TableRowSorter<>(TablaClientes.getModel()));
    }
    
    private void ajustarImagen() {
        //Logo Principal
        ImageIcon iconoOriginal = new ImageIcon("C:\\Users\\Daniel\\Documents\\LavAutos-main\\src\\imagenes\\Lavaito.jpeg");
        Image imagenEscalada = iconoOriginal.getImage().getScaledInstance(lblImagenAuto.getWidth(), lblImagenAuto.getHeight(), Image.SCALE_SMOOTH);
        lblImagenAuto.setIcon(new ImageIcon(imagenEscalada));
        
        //Logo Inicio
        ImageIcon RegInicio = new ImageIcon ("C:\\Users\\Daniel\\Documents\\LavAutos-main\\src\\imagenes\\InicioLogo.png");
        Image LogInicio = RegInicio.getImage().getScaledInstance(LogoInicio.getWidth(), LogoInicio.getHeight(), Image.SCALE_SMOOTH);
        LogoInicio.setIcon (new ImageIcon(LogInicio));
        
        //Logo Clientes
        ImageIcon RegCliente = new ImageIcon ("C:\\Users\\Daniel\\Documents\\LavAutos-main\\src\\imagenes\\Reg.Clientes.png");
        Image LogCliente = RegCliente.getImage().getScaledInstance(LogoCliente.getWidth(), LogoCliente.getHeight(), Image.SCALE_SMOOTH);
        LogoCliente.setIcon (new ImageIcon(LogCliente));
        
        //Logo Vehiculo
        ImageIcon RegVehiculo = new ImageIcon ("C:\\Users\\Daniel\\Documents\\LavAutos-main\\src\\imagenes\\Reg.Vehiculo.png");
        Image LogVehiculo = RegVehiculo.getImage().getScaledInstance(LogoVehiculo.getWidth(), LogoVehiculo.getHeight(), Image.SCALE_SMOOTH);
        LogoVehiculo.setIcon (new ImageIcon(LogVehiculo));
        
        //Logo Servicios
        ImageIcon RegServicios = new ImageIcon ("C:\\Users\\Daniel\\Documents\\LavAutos-main\\src\\imagenes\\LogoServicio.png");
        Image LogServicio = RegServicios.getImage().getScaledInstance(LogoServicios.getWidth(), LogoServicios.getHeight(), Image.SCALE_SMOOTH);
        LogoServicios.setIcon (new ImageIcon(LogServicio));
        
        //Logo Ordenes
        ImageIcon RegOrdenes = new ImageIcon ("C:\\Users\\Daniel\\Documents\\LavAutos-main\\src\\imagenes\\LogoOrden.png");
        Image LogOrdene = RegOrdenes.getImage().getScaledInstance(LogoOrdenes.getWidth(), LogoOrdenes.getHeight(), Image.SCALE_SMOOTH);
        LogoOrdenes.setIcon (new ImageIcon(LogOrdene));
        
        //Logo Busqueda
        ImageIcon RegBusqueda = new ImageIcon ("C:\\Users\\Daniel\\Documents\\LavAutos-main\\src\\imagenes\\LogoBusqueda.png");
        Image LogBusqued = RegBusqueda.getImage().getScaledInstance(LogoBusqueda.getWidth(), LogoBusqueda.getHeight(), Image.SCALE_SMOOTH);
        LogoBusqueda.setIcon (new ImageIcon(LogBusqued));
        
        //Imagen Tab Inicio
        ImageIcon inicioCompleta = new ImageIcon ("C:\\Users\\Daniel\\Documents\\LavAutos-main\\src\\imagenes\\Img.Completa.png");
        Image imagenInicio = inicioCompleta.getImage().getScaledInstance(ImagenInicio.getWidth(), ImagenInicio.getHeight(), Image.SCALE_SMOOTH);
        ImagenInicio.setIcon (new ImageIcon(imagenInicio));
    }
    
    private int obtenerDuracionServicio(String servicio) {
        switch (servicio) {
            case "Lavado Básico": return 20;
            case "Lavado Completo": return 40;
            case "Encerado": return 60;
            case "Lavado de Motor": return 50;
            case "Limpieza Interior": return 45;
            case "Pulido": return 90;
            case "Lavado Premium": return 120;
            default: return 0;
        }
    }
   
    public void actualizarTabla() {
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) TablaClientes.getModel();
        model.setRowCount(0); 
        
        if (ctrlOrden != null && ctrlOrden.getOrdenes() != null) {
            for (Orden o : ctrlOrden.getOrdenes()) {
                if (o != null) {
                 
                    String nombre = "N/A";
                    String apellidos = "N/A";
                    String telefono = "N/A";

                    if (ctrlCliente != null && ctrlCliente.getClientes() != null) {
                        for (Cliente c : ctrlCliente.getClientes()) {
                            if (c != null && c.getIdCliente() == o.getIdCliente()) {
                                nombre = c.getNombre();
                                apellidos = c.getApellidos();
                                telefono = c.getTelefono();
                                break;
                            }
                        }
                    }

                    String horaEntrada = (o.getHoraEntrada() != null)
                            ? o.getHoraEntrada().format(java.time.format.DateTimeFormatter.ofPattern("HH:mm"))
                            : "No reg.";

                    String horaSalida = o.isFinalizada()
                            ? o.getHoraSalidaRealFormateada()
                            : o.getHoraSalidaFormateada();
                    
                    String duracion = o.isFinalizada()
                            ? o.getDuracionRealFormateada()
                            : (o.getDuracionTotal() + " min"); 

                    model.addRow(new Object[]{
                        o.getIdOrden(),
                        nombre,
                        apellidos,
                        telefono,
                        horaEntrada,
                        horaSalida,
                        duracion
                    });
                }
            }
        }
      
        TablaClientes.revalidate();
        TablaClientes.repaint();
    }
    
    private void mostrarTicket(String nombreCliente, double costoFinal, double pago, String tipoPago, boolean tieneReservacion, String infoReservacion) {
        //Fecha y Hora actual
        java.time.LocalDateTime ahora = java.time.LocalDateTime.now();
        String fecha = ahora.format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        String hora = ahora.format(java.time.format.DateTimeFormatter.ofPattern("HH:mm:ss"));

        //Calcular el cambio
        double cambio = pago - costoFinal;

        //Dibujar el ticket 
        StringBuilder ticket = new StringBuilder();
        ticket.append("======================================\n");
        ticket.append("          AUTOLAVADO SISTEMA          \n");
        ticket.append("======================================\n");
        ticket.append("Fecha: ").append(fecha).append("\n");
        ticket.append("Hora:  ").append(hora).append("\n");
        ticket.append("--------------------------------------\n");
        ticket.append("Cliente: ").append(nombreCliente).append("\n");
        if (tieneReservacion) {
            ticket.append("--------------------------------------\n");
            ticket.append(">> CITA AGENDADA:\n");
            ticket.append(">> ").append(infoReservacion).append("\n");
        }
        ticket.append("--------------------------------------\n");
        ticket.append("Tipo de pago: ").append(tipoPago).append("\n");
        ticket.append(String.format("Costo Final:   $%.2f\n", costoFinal));
        ticket.append(String.format("Su Pago:       $%.2f\n", pago));
        ticket.append(String.format("Cambio:        $%.2f\n", cambio));
        ticket.append("======================================\n");
        ticket.append("      ¡GRACIAS POR SU PREFERENCIA!    \n");
        ticket.append("======================================\n");

        javax.swing.JTextArea areaTicket = new javax.swing.JTextArea(ticket.toString());
        areaTicket.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 14));
        areaTicket.setEditable(false);
        areaTicket.setBackground(null); 

        javax.swing.JOptionPane.showMessageDialog(this, areaTicket, "Ticket de Compra", javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void calcularCostoTotal() {
        double total = 0;
        javax.swing.DefaultListModel<String> model = (javax.swing.DefaultListModel<String>) ListaServicios.getModel();

        for (int i = 0; i < model.size(); i++) {
            String servicio = model.getElementAt(i);
            switch (servicio) {
                case "Lavado Básico": total += 80; break;
                case "Lavado Completo": total += 150; break;
                case "Encerado": total += 200; break;
                case "Lavado de Motor": total += 250; break;
                case "Limpieza Interior": total += 180; break;
                case "Pulido": total += 350; break;
                case "Lavado Premium": total += 450; break;
            }
        }

        txtCostoF.setText(String.valueOf(total));
    }
    
    public int obtenerDuracion(String servicio) {
        switch (servicio) {
            case "Lavado Básico":
                return 20;
            case "Lavado Completo":
                return 40;
            case "Encerado":
                return 60;
            case "Lavado de Motor":
                return 50;
            case "Limpieza Interior":
                return 45;
            case "Pulido":
                return 90;
            case "Lavado Premium":
                return 120;
            default:
                return 0;
        }
    }
    
    private void calcularHoraSalidaEstimada() {
        javax.swing.DefaultListModel<String> model = (javax.swing.DefaultListModel<String>) ListaServicios.getModel();
        if (model.isEmpty()) {
            horaInicioServicios = null;
            txtDuracion.setText("");
            return;
        }
        if (horaInicioServicios == null) {
            horaInicioServicios = java.time.LocalTime.now();
        }
        int totalMinutos = 0;
        for (int i = 0; i < model.size(); i++) {
            totalMinutos += obtenerDuracion(model.getElementAt(i));
        }
        java.time.LocalTime horaSalidaEstimada = horaInicioServicios.plusMinutes(totalMinutos);
        String horaSalidaTexto = horaSalidaEstimada.format(java.time.format.DateTimeFormatter.ofPattern("HH:mm"));
        txtDuracion.setText(totalMinutos + " min - Salida est: " + horaSalidaTexto);
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel7 = new javax.swing.JPanel();
        ImagenInicio = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        txtNuevoCliente = new javax.swing.JLabel();
        BotonRegistroCliente = new javax.swing.JButton();
        jLabel26 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        txtNombre = new CampoTextoValidado();
        txtApellidos = new CampoTextoValidado();
        txtTelefono = new CampoTextoValidado();
        txtIdCliente = new CampoTextoValidado();
        jPanel2 = new javax.swing.JPanel();
        txtNuevoVehiculo = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        BotonRegresarV = new javax.swing.JButton();
        BotonRegistrarV = new javax.swing.JButton();
        txtColor = new CampoTextoValidado();
        txtMarca = new CampoTextoValidado();
        txtModelo = new CampoTextoValidado();
        txtTipo = new CampoTextoValidado();
        txtIdVehiculo = new CampoTextoValidado();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtObservacionesV = new javax.swing.JTextPane();
        jPanel3 = new javax.swing.JPanel();
        txtNuevoServicio = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        ComboServicios = new javax.swing.JComboBox<>();
        AgregarS = new javax.swing.JButton();
        jLabel13 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        ListaServicios = new javax.swing.JList<>();
        BotonQuitarS = new javax.swing.JButton();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        BotonRegistrarS = new javax.swing.JButton();
        BotonRegresarS = new javax.swing.JButton();
        TxtServicioID = new CampoTextoValidado();
        txtDuracion = new CampoTextoValidado();
        txtPrecio = new CampoTextoValidado();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtObservacion = new javax.swing.JTextPane();
        jPanel4 = new javax.swing.JPanel();
        txtNuevaOrden = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        FechaI = new com.toedter.calendar.JDateChooser();
        FechaF = new com.toedter.calendar.JDateChooser();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jScrollPane4 = new javax.swing.JScrollPane();
        txtPaneObservacionesO = new javax.swing.JTextPane();
        jLabel25 = new javax.swing.JLabel();
        fechaReservacion = new com.toedter.calendar.JDateChooser();
        BotonGuardarO = new javax.swing.JButton();
        BotonRegresarO = new javax.swing.JButton();
        txtHoraReservacion = new javax.swing.JTextField();
        txtIdOrden = new CampoTextoValidado();
        txtIdCliente0 = new CampoTextoValidado();
        txtCostoF = new CampoTextoValidado();
        txtIdVehiculo0 = new CampoTextoValidado();
        txtIdServicio0 = new CampoTextoValidado();
        switchReservacion = new InterruptorMovil();
        jPanel5 = new javax.swing.JPanel();
        txtBuscarNombre = new javax.swing.JTextField();
        ScrollPane = new javax.swing.JScrollPane();
        TablaClientes = new TablaPersonalizada();
        jLabel2 = new javax.swing.JLabel();
        BotonFinalizar = new javax.swing.JButton();
        indicadorGeneral = new IndicadorEstadoPanel();
        jPanel6 = new javax.swing.JPanel();
        lblImagenAuto = new javax.swing.JLabel();
        LogoInicio = new javax.swing.JLabel();
        LogoCliente = new javax.swing.JLabel();
        LogoVehiculo = new javax.swing.JLabel();
        LogoServicios = new javax.swing.JLabel();
        LogoOrdenes = new javax.swing.JLabel();
        LogoBusqueda = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(153, 153, 255));

        jTabbedPane1.setBackground(new java.awt.Color(255, 255, 255));
        jTabbedPane1.addChangeListener(this::jTabbedPane1StateChanged);

        ImagenInicio.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ImagenInicioMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(ImagenInicio, javax.swing.GroupLayout.DEFAULT_SIZE, 640, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(ImagenInicio, javax.swing.GroupLayout.DEFAULT_SIZE, 499, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Inicio", jPanel7);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        txtNuevoCliente.setFont(new java.awt.Font("Britannic Bold", 2, 30)); // NOI18N
        txtNuevoCliente.setText("NUEVO CLIENTE");

        BotonRegistroCliente.setBackground(new java.awt.Color(255, 153, 0));
        BotonRegistroCliente.setFont(new java.awt.Font("Lucida Bright", 1, 18)); // NOI18N
        BotonRegistroCliente.setText("Registrar Cliente");
        BotonRegistroCliente.addActionListener(this::BotonRegistroClienteActionPerformed);

        jLabel26.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel26.setText("Nombre(s): ");

        jLabel27.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel27.setText("Apellidos: ");

        jLabel28.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel28.setText("Teléfono: ");

        jLabel29.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel29.setText("ID del Cliente:");

        txtNombre.setTipo(CampoTextoValidado.TipoValidacion.SOLO_LETRAS);

        txtApellidos.setTipo(CampoTextoValidado.TipoValidacion.SOLO_LETRAS);

        txtTelefono.setTipo(CampoTextoValidado.TipoValidacion.SOLO_NUMEROS);

        txtIdCliente.setTipo(null);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(0, 177, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(BotonRegistroCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(txtNuevoCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(14, 14, 14)))
                .addGap(198, 198, 198))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel28)
                    .addComponent(jLabel29)
                    .addComponent(jLabel27)
                    .addComponent(jLabel26))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtNombre, javax.swing.GroupLayout.DEFAULT_SIZE, 250, Short.MAX_VALUE)
                    .addComponent(txtApellidos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtTelefono, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtIdCliente, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addComponent(txtNuevoCliente)
                .addGap(71, 71, 71)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel26)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(35, 35, 35)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel27)
                    .addComponent(txtApellidos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 39, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel28)
                    .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(37, 37, 37)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel29)
                    .addComponent(txtIdCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(73, 73, 73)
                .addComponent(BotonRegistroCliente)
                .addGap(70, 70, 70))
        );

        txtNombre.getAccessibleContext().setAccessibleName("");

        jTabbedPane1.addTab("Cliente", jPanel1);

        txtNuevoVehiculo.setFont(new java.awt.Font("Britannic Bold", 2, 30)); // NOI18N
        txtNuevoVehiculo.setText("NUEVO VEHÍCULO");

        jLabel1.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel1.setText("ID del Vehículo:");

        jLabel6.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel6.setText("Marca:");

        jLabel7.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel7.setText("Modelo:");

        jLabel8.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel8.setText("Color:");

        jLabel9.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel9.setText("Tipo:");

        jLabel10.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel10.setText("Observaciones:");

        BotonRegresarV.setBackground(new java.awt.Color(255, 153, 0));
        BotonRegresarV.setFont(new java.awt.Font("Lucida Bright", 1, 18)); // NOI18N
        BotonRegresarV.setText("<----Regresar");
        BotonRegresarV.addActionListener(this::BotonRegresarVActionPerformed);

        BotonRegistrarV.setBackground(new java.awt.Color(255, 153, 0));
        BotonRegistrarV.setFont(new java.awt.Font("Lucida Bright", 1, 18)); // NOI18N
        BotonRegistrarV.setText("Registar Vehiculo");
        BotonRegistrarV.addActionListener(this::BotonRegistrarVActionPerformed);

        txtColor.setTipo(CampoTextoValidado.TipoValidacion.SOLO_LETRAS);

        txtMarca.setTipo(CampoTextoValidado.TipoValidacion.SOLO_LETRAS);

        txtTipo.setTipo(CampoTextoValidado.TipoValidacion.SOLO_LETRAS);

        txtIdVehiculo.setTipo(null);

        jScrollPane1.setViewportView(txtObservacionesV);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(67, 67, 67)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(88, 88, 88))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel10)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 26, Short.MAX_VALUE)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 416, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(BotonRegistrarV, javax.swing.GroupLayout.PREFERRED_SIZE, 223, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtIdVehiculo, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                        .addGap(47, 47, 47))))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7)
                            .addComponent(jLabel8)
                            .addComponent(jLabel9))
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(124, 124, 124)
                                .addComponent(txtNuevoVehiculo, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtColor, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                                    .addComponent(txtMarca, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(txtModelo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(txtTipo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(13, 13, 13)
                        .addComponent(BotonRegresarV)))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addComponent(txtNuevoVehiculo)
                .addGap(46, 46, 46)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtMarca, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addComponent(jLabel1))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(33, 33, 33)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtModelo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7))))
                .addGap(30, 30, 30)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtIdVehiculo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtColor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8))
                .addGap(39, 39, 39)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(txtTipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(71, 71, 71)
                        .addComponent(jLabel10))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(38, 38, 38)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(BotonRegistrarV, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(BotonRegresarV))))
                .addContainerGap(27, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Vehículo", jPanel2);

        txtNuevoServicio.setFont(new java.awt.Font("Britannic Bold", 2, 30)); // NOI18N
        txtNuevoServicio.setText("SERVICIOS ");

        jLabel11.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel11.setText("ID del Servicio:");

        jLabel12.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel12.setText("Tipo de Servicio:");

        ComboServicios.addActionListener(this::ComboServiciosActionPerformed);

        AgregarS.setText("Agregar");
        AgregarS.addActionListener(this::AgregarSActionPerformed);

        jLabel13.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel13.setText("Servicios seleccionados:");

        jScrollPane3.setViewportView(ListaServicios);

        BotonQuitarS.setText("Quitar");
        BotonQuitarS.addActionListener(this::BotonQuitarSActionPerformed);

        jLabel14.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel14.setText("Precio:");

        jLabel15.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel15.setText("Duración:");

        jLabel16.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel16.setText("Observación:");

        BotonRegistrarS.setBackground(new java.awt.Color(255, 153, 0));
        BotonRegistrarS.setFont(new java.awt.Font("Lucida Bright", 1, 18)); // NOI18N
        BotonRegistrarS.setText("Registar Servicio(s)");
        BotonRegistrarS.setActionCommand("Registar Servicios");
        BotonRegistrarS.addActionListener(this::BotonRegistrarSActionPerformed);

        BotonRegresarS.setBackground(new java.awt.Color(255, 153, 0));
        BotonRegresarS.setFont(new java.awt.Font("Lucida Bright", 1, 18)); // NOI18N
        BotonRegresarS.setText("<----Regresar");
        BotonRegresarS.addActionListener(this::BotonRegresarSActionPerformed);

        TxtServicioID.setTipo(null);

        txtDuracion.setTipo(null);

        txtPrecio.setTipo(null);

        jScrollPane2.setViewportView(txtObservacion);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(259, 259, 259)
                .addComponent(txtNuevoServicio)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel12)
                                .addGap(18, 18, 18)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtDuracion, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(ComboServicios, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                                .addGap(10, 10, 10)
                                .addComponent(jLabel11)
                                .addGap(18, 18, 18)
                                .addComponent(TxtServicioID, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGap(27, 27, 27)
                        .addComponent(AgregarS)
                        .addGap(236, 236, 236))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(BotonRegresarS)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(BotonRegistrarS, javax.swing.GroupLayout.PREFERRED_SIZE, 223, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(jLabel14)
                                            .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel15))
                                        .addGap(18, 18, Short.MAX_VALUE)
                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel13)))
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addGap(0, 0, Short.MAX_VALUE)
                                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 401, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(18, 18, 18)
                                .addComponent(BotonQuitarS)))))
                .addGap(18, 18, 18))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(txtNuevoServicio)
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(TxtServicioID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(28, 28, 28)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(ComboServicios, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(AgregarS))
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel15)
                            .addComponent(txtDuracion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(46, 46, 46)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel14)
                            .addComponent(txtPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(BotonQuitarS)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel13)
                                .addGap(18, 18, 18)
                                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addGap(12, 12, 12)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 118, Short.MAX_VALUE)
                        .addGap(18, 18, 18)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(BotonRegresarS)
                            .addComponent(BotonRegistrarS)))
                    .addComponent(jLabel16))
                .addGap(15, 15, 15))
        );

        jTabbedPane1.addTab("Servicios", jPanel3);

        txtNuevaOrden.setFont(new java.awt.Font("Britannic Bold", 2, 30)); // NOI18N
        txtNuevaOrden.setText("ORDEN GENERADA");

        jLabel17.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel17.setText("ID Orden:");

        jLabel18.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel18.setText("Fecha Ingreso:");

        jLabel19.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel19.setText("Fecha Salida:");

        jLabel20.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel20.setText("Costo Final:");

        jLabel21.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel21.setText("ID Cliente:");

        jLabel22.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel22.setText("ID del Vehículo:");

        jLabel23.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel23.setText("ID del Servicio:");

        jLabel24.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel24.setText("Observaciones:");

        jScrollPane4.setViewportView(txtPaneObservacionesO);

        jLabel25.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel25.setText("Reservación:");

        BotonGuardarO.setBackground(new java.awt.Color(255, 153, 0));
        BotonGuardarO.setFont(new java.awt.Font("Lucida Bright", 1, 18)); // NOI18N
        BotonGuardarO.setText("Guardar Orden");
        BotonGuardarO.addActionListener(this::BotonGuardarOActionPerformed);

        BotonRegresarO.setBackground(new java.awt.Color(255, 153, 0));
        BotonRegresarO.setFont(new java.awt.Font("Lucida Bright", 1, 18)); // NOI18N
        BotonRegresarO.setText("<----Regresar");
        BotonRegresarO.addActionListener(this::BotonRegresarOActionPerformed);

        txtHoraReservacion.setEnabled(false);
        txtHoraReservacion.addActionListener(this::txtHoraReservacionActionPerformed);

        txtIdOrden.setTipo(null);

        txtIdCliente0.setTipo(null);

        txtCostoF.setTipo(null);

        txtIdVehiculo0.setTipo(null);

        txtIdServicio0.setTipo(null);

        switchReservacion.addActionListener(this::switchReservacionActionPerformed);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(189, 189, 189)
                .addComponent(txtNuevaOrden)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addGap(9, 9, 9)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel20)
                            .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel18)
                            .addComponent(jLabel22)
                            .addComponent(jLabel23)
                            .addComponent(jLabel19)
                            .addComponent(jLabel17))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(FechaF, javax.swing.GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE)
                            .addComponent(FechaI, javax.swing.GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE)
                            .addComponent(txtIdOrden, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtIdCliente0, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtCostoF, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtIdVehiculo0, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtIdServicio0, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(4, 4, 4)
                        .addComponent(BotonRegresarO)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 75, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel25)
                            .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jScrollPane4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 227, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                                    .addComponent(jLabel24, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(45, 45, 45))))
                        .addGap(42, 42, 42))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(BotonGuardarO, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 223, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                                .addComponent(switchReservacion, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtHoraReservacion)
                                    .addComponent(fechaReservacion, javax.swing.GroupLayout.DEFAULT_SIZE, 141, Short.MAX_VALUE))))
                        .addGap(28, 28, 28))))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addComponent(txtNuevaOrden)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel24)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                        .addGap(2, 2, 2)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel17)
                            .addComponent(txtIdOrden, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(10, 10, 10)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(FechaI, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel18))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel19)
                            .addComponent(FechaF, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(19, 19, 19)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel21)
                            .addComponent(txtIdCliente0, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel20)
                            .addComponent(txtCostoF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(fechaReservacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtHoraReservacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(108, 108, 108))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel25)
                                .addGap(30, 30, 30)
                                .addComponent(switchReservacion, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel22)
                                    .addComponent(txtIdVehiculo0, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel23)
                                    .addComponent(txtIdServicio0, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(125, 125, 125)))
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BotonRegresarO)
                    .addComponent(BotonGuardarO))
                .addGap(81, 81, 81))
        );

        jTabbedPane1.addTab("Ordenes", jPanel4);

        txtBuscarNombre.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtBuscarNombreKeyReleased(evt);
            }
        });

        TablaClientes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Nombre", "Apellidos", "Teléfono", "Entrada", "Salida", "Duración"
            }
        ));
        TablaClientes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TablaClientesMouseClicked(evt);
            }
        });
        ScrollPane.setViewportView(TablaClientes);

        jLabel2.setText("BUSCAR CLIENTE:");

        BotonFinalizar.setText("Finalizar Servicio");
        BotonFinalizar.addActionListener(this::BotonFinalizarActionPerformed);

        javax.swing.GroupLayout indicadorGeneralLayout = new javax.swing.GroupLayout(indicadorGeneral);
        indicadorGeneral.setLayout(indicadorGeneralLayout);
        indicadorGeneralLayout.setHorizontalGroup(
            indicadorGeneralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 150, Short.MAX_VALUE)
        );
        indicadorGeneralLayout.setVerticalGroup(
            indicadorGeneralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 34, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(ScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 646, Short.MAX_VALUE)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(jLabel2)
                        .addGap(18, 18, 18)
                        .addComponent(txtBuscarNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(indicadorGeneral, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(36, 36, 36))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(BotonFinalizar, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtBuscarNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel2))
                    .addComponent(indicadorGeneral, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(17, 17, 17)
                .addComponent(ScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 354, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(BotonFinalizar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(18, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Vista General", jPanel5);

        jPanel6.setBackground(new java.awt.Color(204, 204, 255));

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        LogoInicio.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                LogoInicioMouseClicked(evt);
            }
        });

        LogoCliente.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                LogoClienteMouseClicked(evt);
            }
        });

        LogoVehiculo.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                LogoVehiculoMouseClicked(evt);
            }
        });

        LogoServicios.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                LogoServiciosMouseClicked(evt);
            }
        });

        LogoOrdenes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                LogoOrdenesMouseClicked(evt);
            }
        });

        LogoBusqueda.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                LogoBusquedaMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(78, 78, 78)
                        .addComponent(lblImagenAuto, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(123, 123, 123)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(LogoVehiculo, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(LogoCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(LogoServicios, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(LogoOrdenes, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(LogoBusqueda, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(LogoInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(90, 90, 90)
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 652, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 540, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 11, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(lblImagenAuto, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(LogoInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(LogoCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(LogoVehiculo, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(LogoServicios, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(LogoOrdenes, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(LogoBusqueda, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BotonRegistroClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonRegistroClienteActionPerformed
        String nombre = txtNombre.getText().trim();
        String apellidos = txtApellidos.getText().trim();
        String telefono = txtTelefono.getText().trim();

        Cliente nuevoCliente = ctrlCliente.registrarCliente(nombre, apellidos, telefono);

        if (nuevoCliente != null) {
            
            txtIdCliente.setText(String.valueOf(ctrlCliente.generarId()));

            javax.swing.table.DefaultTableModel modelo = (javax.swing.table.DefaultTableModel) TablaClientes.getModel();
            Object[] fila = { nuevoCliente.getIdCliente(), nuevoCliente.getNombre(), nuevoCliente.getApellidos(), nuevoCliente.getTelefono() };
            modelo.addRow(fila);

            javax.swing.JOptionPane.showMessageDialog(this, "¡Cliente " + nuevoCliente.getNombre() + " registrado correctamente!");
            txtNombre.setText("");
            txtApellidos.setText("");
            txtTelefono.setText("");

            jTabbedPane1.setSelectedIndex(2); 
        } else {
           
            javax.swing.JOptionPane.showMessageDialog(this, "Llena todos los campos");
        }
    }//GEN-LAST:event_BotonRegistroClienteActionPerformed

    private void BotonRegistrarVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonRegistrarVActionPerformed
        String marca = txtMarca.getText().trim();
        String modelo = txtModelo.getText().trim();
        String color = txtColor.getText().trim();
        String tipo = txtTipo.getText().trim();
        String observaciones = txtObservacionesV.getText().trim();

        Vehiculo nuevoVehiculo = ctrlVehiculo.registrarVehiculo(marca, modelo, color, tipo, observaciones);

        if (nuevoVehiculo != null) {
           
            txtIdVehiculo.setText(String.valueOf(ctrlVehiculo.generarId()));

            javax.swing.JOptionPane.showMessageDialog(this, "¡Vehículo " + nuevoVehiculo.getMarca() + " registrado correctamente!");

            txtMarca.setText("");
            txtModelo.setText("");
            txtColor.setText("");
            txtTipo.setText("");
            txtObservacionesV.setText("");
            
            txtObservacion.setEditable(false);
            jTabbedPane1.setSelectedIndex(3);
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Llena todos los campos obligatorios");
        }
    }//GEN-LAST:event_BotonRegistrarVActionPerformed

    private void BotonRegresarVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonRegresarVActionPerformed
        // TODO add your handling code here:
        jTabbedPane1.setSelectedIndex(1);
    }//GEN-LAST:event_BotonRegresarVActionPerformed

    private void ComboServiciosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ComboServiciosActionPerformed
        // TODO add your handling code here:
        String seleccionado = (String) ComboServicios.getSelectedItem();
        switch (seleccionado) {
            case "Lavado Básico":
                txtPrecio.setText("80");
                txtDuracion.setText("20 min");
                txtObservacion.setText("Lavado de carrocería con agua a presión, enjabonado de llantas, enjuague y secado rápido.");
                break;
            case "Lavado Completo":
                txtPrecio.setText("150");
                txtDuracion.setText("40 min");
                txtObservacion.setText("Incluye el lavado exterior más el aspirado de interiores, limpieza de tapetes, tablero, y limpieza de vidrios por dentro y por fuera.");
                break;
            case "Encerado":
                txtPrecio.setText("200");
                txtDuracion.setText("60 min");
                txtObservacion.setText("Encerado de la carrocería para proteger la pintura contra el sol y el polvo, dándole un acabado brillante.");
                break;
            case "Lavado de Motor":
                txtPrecio.setText("250");
                txtDuracion.setText("50 min");
                txtObservacion.setText("Desengrasado y limpieza del compartimiento del motor.");
                break;
            case "Limpieza Interior":
                txtPrecio.setText("180");
                txtDuracion.setText("45 min");
                txtObservacion.setText("Limpieza profunda a detalle de asientos, alfombras y el cielo del vehículo, usando máquinas de inyección-extracción.");
                break;
            case "Pulido":
                txtPrecio.setText("350");
                txtDuracion.setText("90 min");
                txtObservacion.setText("Restauración de las micas de los faros delanteros para quitarles lo opaco y amarillo.");
                break;
            case "Lavado Premium":
                txtPrecio.setText("450");
                txtDuracion.setText("120 min");
                txtObservacion.setText(" Eliminación de rayones leves, manchas de pintura, residuos de contaminación y pequeñas imperfecciones de la pintura mediante pulido con máquina y compuestos especiales.");
                break;
        }
    }//GEN-LAST:event_ComboServiciosActionPerformed

    private void AgregarSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AgregarSActionPerformed
        String servicio = (String) ComboServicios.getSelectedItem();
        javax.swing.DefaultListModel<String> model = (javax.swing.DefaultListModel<String>) ListaServicios.getModel();
        
        if (!model.contains(servicio)) {          
            model.addElement(servicio);          
            ctrlServicio.agregarServicioSeleccionado(servicio);           
            calcularCostoTotal(); 
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Este servicio ya fue agregado");
        }
    }//GEN-LAST:event_AgregarSActionPerformed

    private void BotonQuitarSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonQuitarSActionPerformed
        // TODO add your handling code here:
        int indice = ListaServicios.getSelectedIndex();
        if (indice != -1) {
            javax.swing.DefaultListModel<String> model = 
                (javax.swing.DefaultListModel<String>) ListaServicios.getModel();
            model.remove(indice);
            ctrlServicio.limpiarSeleccionados();
            for (int i = 0; i < model.size(); i++) {
                ctrlServicio.agregarServicioSeleccionado(model.getElementAt(i));
            }
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Selecciona un servicio de la lista para quitar");
        }
        calcularCostoTotal();
        
    }//GEN-LAST:event_BotonQuitarSActionPerformed

    private void BotonRegresarSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonRegresarSActionPerformed
        // TODO add your handling code here:
        jTabbedPane1.setSelectedIndex(2);
    }//GEN-LAST:event_BotonRegresarSActionPerformed

    private void BotonRegistrarSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonRegistrarSActionPerformed
        // TODO add your handling code here:
        javax.swing.DefaultListModel<String> model = (javax.swing.DefaultListModel<String>) ListaServicios.getModel();
        if (model.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Agrega al menos un servicio");
            return;
        }
        javax.swing.JOptionPane.showMessageDialog(this, "Servicios registrados correctamente");
        jTabbedPane1.setSelectedIndex(4);
    }//GEN-LAST:event_BotonRegistrarSActionPerformed

    private void jTabbedPane1StateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_jTabbedPane1StateChanged
        // TODO add your handling code here:
        int index = jTabbedPane1.getSelectedIndex();

        if (index == 4) {
            txtIdCliente0.setText(String.valueOf(ctrlCliente.getContador()));
            txtIdVehiculo0.setText(String.valueOf(ctrlVehiculo.getContador()));
            txtIdServicio0.setText(String.valueOf(ctrlServicio.generarId()));

            double total = 0;
            javax.swing.DefaultListModel<String> model = (javax.swing.DefaultListModel<String>) ListaServicios.getModel();

            for (int i = 0; i < model.size(); i++) {
                String servicio = model.getElementAt(i);
                switch (servicio) {
                    case "Lavado Básico":
                        total += 80;
                        break;
                    case "Lavado Completo":
                        total += 150;
                        break;
                    case "Encerado":
                        total += 200;
                        break;
                    case "Lavado de Motor":
                        total += 250;
                        break;
                    case "Limpieza Interior":
                        total += 180;
                        break;
                    case "Pulido":
                        total += 350;
                        break;
                    case "Lavado Premium":
                        total += 450;
                        break;
                }
                
            }
            calcularCostoTotal();
            txtCostoF.setText(String.valueOf(total));
        }

        if (index == 5) {
            actualizarTabla();
        }
    }//GEN-LAST:event_jTabbedPane1StateChanged

    private void BotonGuardarOActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonGuardarOActionPerformed
        // TODO add your handling code here:
        int idOrden = Integer.parseInt(txtIdOrden.getText());
        int idCliente = Integer.parseInt(txtIdCliente0.getText());
        int idVehiculo = Integer.parseInt(txtIdVehiculo0.getText());
        int idServicio = Integer.parseInt(txtIdServicio0.getText());
        double costoFinal = Double.parseDouble(txtCostoF.getText());
        String observaciones = txtPaneObservacionesO.getText();
        boolean reservacion = switchReservacion.isSelected();
        String infoRes = "";
        
        if (reservacion) {
            if (fechaReservacion.getDate() == null || txtHoraReservacion.getText().trim().isEmpty()) {
                javax.swing.JOptionPane.showMessageDialog(this, "Por favor, ingresa la fecha y hora de la reservación.");
                return;
            }
            String fechaCapturada = new java.text.SimpleDateFormat("dd/MM/yyyy").format(fechaReservacion.getDate());
            String horaCapturada = txtHoraReservacion.getText().trim();
            infoRes = fechaCapturada + " a las " + horaCapturada;
        }
        
        java.util.Date fechaSeleccionada = FechaI.getDate();
        java.util.Date fechaHoy = new java.util.Date();
        java.util.Calendar calHoy = java.util.Calendar.getInstance();
        
        calHoy.set(java.util.Calendar.HOUR_OF_DAY, 0);
        calHoy.set(java.util.Calendar.MINUTE, 0);
        calHoy.set(java.util.Calendar.SECOND, 0);
        calHoy.set(java.util.Calendar.MILLISECOND, 0);
        
        java.util.Date fechaHoySinHora = calHoy.getTime();
        
        if (fechaSeleccionada != null && fechaSeleccionada.before(fechaHoySinHora)) {
            javax.swing.JOptionPane.showMessageDialog(this, "La fecha de ingreso no puede ser un día anterior a hoy.");
            return; 
        }
        if (FechaI.getDate() == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Agrega la fecha de ingreso");
            return;
        }

        String fechaIngreso = new java.text.SimpleDateFormat("dd/MM/yyyy").format(FechaI.getDate());
        String fechaSalida = FechaF.getDate() != null ? 
            new java.text.SimpleDateFormat("dd/MM/yyyy").format(FechaF.getDate()) : "";

        Object[] opcionesPago = {"Efectivo", "Tarjeta", "Transferencia"};
        String tipoPago = (String) javax.swing.JOptionPane.showInputDialog(this, "Seleccione el tipo de pago:", 
                "Tipo de Pago", javax.swing.JOptionPane.QUESTION_MESSAGE, null, opcionesPago, opcionesPago[0]);

        if (tipoPago == null) return; 

        String pagoStr = javax.swing.JOptionPane.showInputDialog(this, "El costo es: $" + costoFinal + "\n¿Con cuánto paga el cliente?");
        if (pagoStr == null || pagoStr.trim().isEmpty()) return; 

        double pagoMonto = Double.parseDouble(pagoStr);

        if(pagoMonto < costoFinal){
             javax.swing.JOptionPane.showMessageDialog(this, "El pago no puede ser menor al costo final.");
             return;
        }
        
        int duracionTotal = 0;
        javax.swing.DefaultListModel<String> modelServiciosOrden = (javax.swing.DefaultListModel<String>) ListaServicios.getModel();
        for (int i = 0; i < modelServiciosOrden.size(); i++) {
            duracionTotal += obtenerDuracionServicio(modelServiciosOrden.getElementAt(i));
        }
        
        Orden o = new Orden(idOrden, duracionTotal, fechaIngreso, fechaSalida, costoFinal,
                idServicio, idCliente, idVehiculo, observaciones, reservacion, infoRes);
        
        ctrlOrden.agregarOrden(o);
        
        String nombreCompleto = "Público en General";
        for(Cliente c : ctrlCliente.getClientes()){
            if(c.getIdCliente() == idCliente){
                nombreCompleto = c.getNombre() + " " + c.getApellidos();
                break;
            }
        }
        
        mostrarTicket(nombreCompleto, costoFinal, pagoMonto, tipoPago, reservacion, infoRes);
        actualizarTabla();
        
        txtHoraReservacion.setText("");
        fechaReservacion.setDate(null);
        jTabbedPane1.setSelectedIndex(5);
    }//GEN-LAST:event_BotonGuardarOActionPerformed

    private void BotonRegresarOActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonRegresarOActionPerformed
        // TODO add your handling code here:
        jTabbedPane1.setSelectedIndex(3);
    }//GEN-LAST:event_BotonRegresarOActionPerformed

    private void ImagenInicioMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ImagenInicioMouseClicked
        // TODO add your handling code here:
        jTabbedPane1.setSelectedIndex(1);
    }//GEN-LAST:event_ImagenInicioMouseClicked

    private void LogoInicioMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LogoInicioMouseClicked
        // TODO add your handling code here:
        jTabbedPane1.setSelectedIndex(0);
    }//GEN-LAST:event_LogoInicioMouseClicked

    private void LogoClienteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LogoClienteMouseClicked
        // TODO add your handling code here:
        jTabbedPane1.setSelectedIndex(1);
    }//GEN-LAST:event_LogoClienteMouseClicked

    private void LogoVehiculoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LogoVehiculoMouseClicked
        // TODO add your handling code here:
        jTabbedPane1.setSelectedIndex(2);
    }//GEN-LAST:event_LogoVehiculoMouseClicked

    private void LogoServiciosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LogoServiciosMouseClicked
        // TODO add your handling code here:
        jTabbedPane1.setSelectedIndex(3);
    }//GEN-LAST:event_LogoServiciosMouseClicked

    private void LogoOrdenesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LogoOrdenesMouseClicked
        // TODO add your handling code here:
        jTabbedPane1.setSelectedIndex(4);
    }//GEN-LAST:event_LogoOrdenesMouseClicked

    private void LogoBusquedaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LogoBusquedaMouseClicked
        // TODO add your handling code here:
        jTabbedPane1.setSelectedIndex(5);
    }//GEN-LAST:event_LogoBusquedaMouseClicked

    private void txtBuscarNombreKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtBuscarNombreKeyReleased
        // TODO add your handling code here:
        String textoBusqueda = txtBuscarNombre.getText().trim();
        javax.swing.table.DefaultTableModel modelo = (javax.swing.table.DefaultTableModel) TablaClientes.getModel();
        javax.swing.table.TableRowSorter<javax.swing.table.DefaultTableModel> sorter = new javax.swing.table.TableRowSorter<>(modelo);
        TablaClientes.setRowSorter(sorter);

        if (textoBusqueda.length() == 0) {
           
            sorter.setRowFilter(null);
        } else {
            
            String[] palabras = textoBusqueda.split(" ");
            java.util.List<javax.swing.RowFilter<Object,Object>> filtros = new java.util.ArrayList<>();
            
            for (String palabra : palabras) {
                
                filtros.add(javax.swing.RowFilter.regexFilter("(?i)" + palabra)); 
            }
            
            sorter.setRowFilter(javax.swing.RowFilter.andFilter(filtros));
        }
    }//GEN-LAST:event_txtBuscarNombreKeyReleased

    private void txtHoraReservacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtHoraReservacionActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtHoraReservacionActionPerformed

    private void BotonFinalizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonFinalizarActionPerformed
        int fila = TablaClientes.getSelectedRow();
        if (fila == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Selecciona una orden de la lista.");
            return;
        }

        int idOrden = (int) TablaClientes.getValueAt(fila, 0);
        Orden ordenFinalizada = ctrlOrden.buscarOrden(idOrden);

        String mensajeTiempo = "";
        if (ordenFinalizada != null) {
            ordenFinalizada.registrarSalidaReal();
            mensajeTiempo = "\nHora de entrada: " + ordenFinalizada.getHoraEntrada().format(java.time.format.DateTimeFormatter.ofPattern("HH:mm"))
                    + "\nHora de salida: " + ordenFinalizada.getHoraSalidaRealFormateada()
                    + "\nTiempo total en servicio: " + ordenFinalizada.getDuracionRealFormateada();
        }

        ctrlOrden.eliminarOrden(idOrden);

        actualizarTabla();

        javax.swing.JOptionPane.showMessageDialog(this, "Servicio finalizado y entregado." + mensajeTiempo);
    }//GEN-LAST:event_BotonFinalizarActionPerformed

    private void TablaClientesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TablaClientesMouseClicked
        int fila = TablaClientes.getSelectedRow();
        if (fila != -1) {
            indicadorGeneral.setEstado(IndicadorEstadoPanel.Estado.EN_PROCESO);
        }
    }//GEN-LAST:event_TablaClientesMouseClicked

    private void switchReservacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_switchReservacionActionPerformed
        boolean tieneReserva = switchReservacion.isSelected();
        fechaReservacion.setEnabled(tieneReserva);
        txtHoraReservacion.setEnabled(tieneReserva);

        if (!tieneReserva) {
            fechaReservacion.setDate(null);
            txtHoraReservacion.setText("");
        }
    }//GEN-LAST:event_switchReservacionActionPerformed
   
  
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new VistaLavAutos().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AgregarS;
    private javax.swing.JButton BotonFinalizar;
    private javax.swing.JButton BotonGuardarO;
    private javax.swing.JButton BotonQuitarS;
    private javax.swing.JButton BotonRegistrarS;
    private javax.swing.JButton BotonRegistrarV;
    private javax.swing.JButton BotonRegistroCliente;
    private javax.swing.JButton BotonRegresarO;
    private javax.swing.JButton BotonRegresarS;
    private javax.swing.JButton BotonRegresarV;
    private javax.swing.JComboBox<String> ComboServicios;
    private com.toedter.calendar.JDateChooser FechaF;
    private com.toedter.calendar.JDateChooser FechaI;
    private javax.swing.JLabel ImagenInicio;
    private javax.swing.JList<String> ListaServicios;
    private javax.swing.JLabel LogoBusqueda;
    private javax.swing.JLabel LogoCliente;
    private javax.swing.JLabel LogoInicio;
    private javax.swing.JLabel LogoOrdenes;
    private javax.swing.JLabel LogoServicios;
    private javax.swing.JLabel LogoVehiculo;
    private javax.swing.JScrollPane ScrollPane;
    private TablaPersonalizada TablaClientes;
    private CampoTextoValidado TxtServicioID;
    private javax.swing.ButtonGroup buttonGroup1;
    private com.toedter.calendar.JDateChooser fechaReservacion;
    private IndicadorEstadoPanel indicadorGeneral;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JLabel lblImagenAuto;
    private InterruptorMovil switchReservacion;
    private CampoTextoValidado txtApellidos;
    private javax.swing.JTextField txtBuscarNombre;
    private CampoTextoValidado txtColor;
    private CampoTextoValidado txtCostoF;
    private CampoTextoValidado txtDuracion;
    private javax.swing.JTextField txtHoraReservacion;
    private CampoTextoValidado txtIdCliente;
    private CampoTextoValidado txtIdCliente0;
    private CampoTextoValidado txtIdOrden;
    private CampoTextoValidado txtIdServicio0;
    private CampoTextoValidado txtIdVehiculo;
    private CampoTextoValidado txtIdVehiculo0;
    private CampoTextoValidado txtMarca;
    private CampoTextoValidado txtModelo;
    private CampoTextoValidado txtNombre;
    private javax.swing.JLabel txtNuevaOrden;
    private javax.swing.JLabel txtNuevoCliente;
    private javax.swing.JLabel txtNuevoServicio;
    private javax.swing.JLabel txtNuevoVehiculo;
    private javax.swing.JTextPane txtObservacion;
    private javax.swing.JTextPane txtObservacionesV;
    private javax.swing.JTextPane txtPaneObservacionesO;
    private CampoTextoValidado txtPrecio;
    private CampoTextoValidado txtTelefono;
    private CampoTextoValidado txtTipo;
    // End of variables declaration//GEN-END:variables
}
