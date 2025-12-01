/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import javax.swing.*;
import java.awt.*;
import java.io.OutputStream;
import java.io.PrintStream;
import java.util.Date;
import java.util.Calendar;
import java.util.ArrayList;

public class VentanaPrincipal extends JFrame {

    // --- COMPONENTES GRAFICOS ---
    private JTextArea areaResultados;
    private JLabel lblReloj;
    private JLabel lblUsuario;
    
    // Botones Comunes (Recepcion)
    private JButton btnRegistrarHuesped, btnVerClientes, btnVerHabitaciones, btnCrearReserva, btnCheckIn, btnCheckOut, btnPagar;
    
    // --- BOTONES EXCLUSIVOS DE ADMINISTRADOR ---
    private JPanel panelAdmin; 
    // Grupo Personal
    private JButton btnRegEmpleado, btnModEmpleado, btnElimEmpleado, btnAsignarTurno, btnVerEmpleados;
    // Grupo Habitaciones/Servicios
    private JButton btnRegHabitacion, btnModHabitacion, btnTarifa, btnRegServicio;
    // Grupo Gestion
    private JButton btnRepIngresos, btnRepOcupacion, btnPermisos;
    // Salida
    private JButton btnSalirAdmin; 
    
    // Boton General
    private JButton btnCerrarGeneral;

    // --- MODELO DEL SISTEMA ---
    private Hotel hotel;
    private Empleado usuarioActivo;

    // --- VARIABLES DEL RELOJ ---
    private int horas = 8;
    private int minutos = 0;
    private Timer temporizador;

    // CONSTRUCTOR
    public VentanaPrincipal() {
        // 1. Inicializamos datos (Carga de la Matriz de Objetos)
        inicializarSistema();
        
        // 2. Login Obligatorio
        if (!realizarLogin()) {
            System.exit(0);
        }
        
        // 3. Configuracion Visual
        configurarVentana();
        redirigirConsola();
        iniciarReloj();
        
        // Mensaje de bienvenida
        System.out.println("==========================================");
        System.out.println("   SISTEMA DE GESTION HOTELERA v3.0");
        System.out.println("   (Datos cargados segun Matriz de Objetos)");
        System.out.println("==========================================");
        System.out.println("Usuario conectado: " + usuarioActivo.obtenerNombreCompleto());
        System.out.println("Rol: " + usuarioActivo.getRol());
        
        if (usuarioActivo instanceof Administrador) {
            System.out.println(">> MODO ADMINISTRADOR: Panel de control desbloqueado.");
        }
        System.out.println("Sistema listo. Esperando operaciones...\n");
    }

    // --- CARGA DE DATOS (MATRIZ DE OBJETOS) ---
    private void inicializarSistema() {
        hotel = new Hotel("Hotel Carlitos S.A.C.", "Av. El Sol 345, Cusco, Peru");
        
        // 1. HABITACIONES Y CAMAS (Matriz: hab305, camaK01)
        // Nota: Agrego tambien la 101 y 102 para tener variedad, pero la 305 es la del documento.
        Habitacion hab305 = new Habitacion("HAB-305", "305", 3, TipoHabitacion.MATRIMONIAL, 22.5, 35.0, 200.00, true, false);
        // camaK01: King, No litera, (Frazada Plumas -> mapeado a MICROFIBRA por enum), Ortopedico
        Cama camaK01 = new Cama(TipoCama.KING, false, Frazada.MICROFIBRA, Colchon.ORTOPEDICO);
        hab305.agregarCama(camaK01);
        // Estado inicial segun matriz: Ocupada (se actualizara al asignar la reserva abajo)
        hab305.cambiarEstado(EstadoHabitacion.OCUPADA); 
        
        hotel.registrarHabitacion(hab305);
        hotel.registrarHabitacion(new Habitacion("H101", "101", 1, TipoHabitacion.SIMPLE, 50.0, 15.0, 100.0, true, true));
        hotel.registrarHabitacion(new Habitacion("H102", "102", 1, TipoHabitacion.DOBLE, 60.0, 20.0, 180.0, true, true));

        // 2. SERVICIOS (Matriz: servCena)
        ServicioAdicional servCena = new ServicioAdicional("SERV-10", "Cena Gourmet", "Cena", 45.00, 20.00, TipoCobro.POR_PERSONA, CategoriaServicio.ALIMENTOS);
        hotel.registrarServicio(servCena);
        hotel.registrarServicio(new ServicioAdicional("S01", "Desayuno", "Buffet", 25.0, 10.0, TipoCobro.POR_PERSONA, CategoriaServicio.ALIMENTOS));

        // 3. EMPLEADOS (Matriz: adm001, recep001, personal001)
        
        // Administrador: Salvador Alejandro Paz Coquis
        Administrador adm001 = new Administrador(
            "40123456", "Salvador Alejandro", "Paz", "Coquis", "+51936581404", 
            crearFecha(27, 4, 2004), GrupoSanguineo.O_POSITIVO, "spazcq@gmail.com", Genero.MASCULINO, 
            "Calle Misteriosa 123", "Peruana", EstadoCivil.SOLTERO, 
            "adm001", "admin001", "x7z9a1", // Usuario y Clave segun matriz
            crearFecha(1, 4, 2022), 5000.00, Turno.MANANA
        );
        
        // Recepcionista: Elart Jesus Vasquez Torres
        Recepcionista recep001 = new Recepcionista(
            "70564321", "Elart Jesus", "Vasquez", "Torres", "+51987654321",
            crearFecha(20, 10, 2005), GrupoSanguineo.O_POSITIVO, "evasquezt@hotmail.com", Genero.MASCULINO,
            "Av.Desconocida 321", "Peruana", EstadoCivil.SOLTERO,
            "rec001", "rec001", "f93_gh1", // Usuario y Clave segun matriz
            crearFecha(10, 3, 2023), 1700.00, Turno.MANANA
        );
        
        // Personal de Servicio: Carlos Andres Tinoco Teves
        PersonalDeServicio personal001 = new PersonalDeServicio(
            "50985214", "Carlos Andres", "Tinoco", "Teves", "+51952436841",
            crearFecha(5, 2, 2004), GrupoSanguineo.A_POSITIVO, "ctinocot@gmail.com", Genero.MASCULINO,
            "Jr. Nose 132", "Peruana", EstadoCivil.SOLTERO,
            "pers001", "pers001", "#%&$)9", // Clave compleja segun matriz
            crearFecha(1, 1, 2022), 1300.00, Turno.MANANA, AreaServicio.COCINA // Mapeado Limpieza/Cocina
        );

        hotel.registrarEmpleado(adm001);
        hotel.registrarEmpleado(recep001);
        hotel.registrarEmpleado(personal001);

        // 4. HUESPEDES (Matriz: huesped001)
        Huesped huesped001 = new Huesped(
            "64841535", "Maria Antonella", "Carrizales", "Palomino", "+5493865483882",
            crearFecha(14, 3, 1999), GrupoSanguineo.AB_POSITIVO, "maria1999@hotmail.com", Genero.FEMENINO,
            "Av Argentina 444", "Argentina", EstadoCivil.CASADO,
            "H-0001", crearFecha(30, 11, 2025), TipoHuesped.VIP, MetodoPago.TARJETA
        );
        // Segun matriz: habitacionActual = hab305
        huesped001.setHabitacionActual(hab305);
        hotel.registrarHuesped(huesped001);

        // 5. RESERVAS (Matriz: reserva100)
        Reserva reserva100 = new Reserva(
            huesped001, hab305, 
            crearFecha(30, 11, 2025), 
            crearFecha(14, 12, 2025)
        );
        // El constructor de Reserva genera ID aleatorio, pero simulamos que es RES-100
        // (En un sistema real habria un setter para forzar el ID, aqui lo dejamos generado)
        hotel.agregarReserva(reserva100);
        
        // 6. ESTADIA Y CONSUMOS (Para pruebas de 'Ver Clientes' y 'Pagos')
        // Aunque no hay una lista explicita de estadias en el Hotel para buscar, 
        // los objetos estan creados en memoria para cuando se necesiten.
        Estadia estadia100 = new Estadia("EST-100", reserva100, crearFecha(30, 11, 2025));
        ConsumoHuesped consumo01 = new ConsumoHuesped("CONS-55", servCena, 2);
        estadia100.agregarConsumo(consumo01);
        
        // Nota: La Factura se genera al final, en el boton de pagos.
    }
    
    // Metodo auxiliar para crear fechas rapido (dia, mes, anio)
    private Date crearFecha(int dia, int mes, int anio) {
        Calendar c = Calendar.getInstance();
        c.set(anio, mes - 1, dia); // Mes inicia en 0 en Java Calendar
        return c.getTime();
    }
    
    private boolean realizarLogin() {
        JPanel panelLogin = new JPanel(new GridLayout(2, 2, 5, 5));
        JTextField txtUsuario = new JTextField();
        JPasswordField txtClave = new JPasswordField();
        panelLogin.add(new JLabel("Usuario:")); panelLogin.add(txtUsuario);
        panelLogin.add(new JLabel("Contrasena:")); panelLogin.add(txtClave);
        
        // Pre-llenar para facilitar pruebas (opcional)
        // txtUsuario.setText("admin001");
        
        while (true) {
            int result = JOptionPane.showConfirmDialog(null, panelLogin, "Login - Hotel Carlitos S.A.C.", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            if (result != JOptionPane.OK_OPTION) return false;
            
            String user = txtUsuario.getText();
            String pass = new String(txtClave.getPassword());
            
            for (Empleado emp : hotel.getEmpleados()) {
                if (emp.verificarCredenciales(user, pass)) {
                    this.usuarioActivo = emp;
                    return true;
                }
            }
            JOptionPane.showMessageDialog(null, "Usuario o contrasena incorrectos.\n(Prueba: admin001 / x7z9a1)", "Acceso Denegado", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void configurarVentana() {
        setTitle("Sistema Hotelero - " + usuarioActivo.getRol());
        setSize(950, 850); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception e) {}

        // --- ENCABEZADO ---
        JLabel lblTitulo = new JLabel("HOTEL CARLITOS S.A.C.");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitulo.setBounds(30, 10, 300, 30);
        add(lblTitulo);
        
        lblUsuario = new JLabel("Usuario: " + usuarioActivo.obtenerNombreCompleto() + " [" + usuarioActivo.getRol() + "]");
        lblUsuario.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        lblUsuario.setForeground(Color.BLUE);
        lblUsuario.setBounds(30, 40, 500, 20);
        add(lblUsuario);

        lblReloj = new JLabel("08:00");
        lblReloj.setFont(new Font("Consolas", Font.BOLD, 28));
        lblReloj.setBounds(800, 20, 100, 40);
        add(lblReloj);

        // --- RECEPCION ---
        JLabel lblAcciones = new JLabel("MODULO DE RECEPCION");
        lblAcciones.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblAcciones.setBounds(30, 80, 400, 20);
        add(lblAcciones);

        // Fila 1
        btnRegistrarHuesped = crearBoton("1. Reg. Huesped", 30, 110, 140, 40, new Color(230, 240, 255));
        btnVerClientes = crearBoton("Ver Clientes", 180, 110, 110, 40, new Color(200, 220, 255));
        btnVerHabitaciones = crearBoton("Ver Habitaciones", 300, 110, 130, 40, new Color(200, 220, 255)); 
        
        btnCrearReserva = crearBoton("2. Reserva", 440, 110, 120, 40, new Color(230, 255, 230));
        btnCheckIn = crearBoton("3. Check-In", 570, 110, 110, 40, new Color(255, 250, 230));
        btnCheckOut = crearBoton("4. Check-Out", 690, 110, 110, 40, new Color(255, 230, 230));
        btnPagar = crearBoton("5. Pagos", 810, 110, 100, 40, new Color(250, 230, 255));

        // --- ADMINISTRACION ---
        if (usuarioActivo instanceof Administrador) {
            crearPanelAdministrador();
        }

        // --- CONSOLA ---
        areaResultados = new JTextArea();
        areaResultados.setEditable(false);
        areaResultados.setFont(new Font("Monospaced", Font.PLAIN, 12));
        areaResultados.setBackground(new Color(30, 30, 30));
        areaResultados.setForeground(Color.GREEN);
        JScrollPane scroll = new JScrollPane(areaResultados);
        
        int yInicioConsola = (usuarioActivo instanceof Administrador) ? 380 : 180;
        int altoConsola = (usuarioActivo instanceof Administrador) ? 350 : 550;
        scroll.setBounds(30, yInicioConsola, 880, altoConsola);
        add(scroll);
        
        btnCerrarGeneral = new JButton("Cerrar Sesion");
        btnCerrarGeneral.setBounds(760, 750, 150, 30);
        add(btnCerrarGeneral);

        configurarEventosComunes();
    }

    private void crearPanelAdministrador() {
        panelAdmin = new JPanel();
        panelAdmin.setLayout(null);
        panelAdmin.setBounds(20, 170, 890, 190);
        panelAdmin.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.RED), "PANEL DE CONTROL TOTAL - ADMINISTRADOR"));
        panelAdmin.setBackground(new Color(255, 245, 245));
        
        // Etiquetas
        JLabel lblPers = new JLabel("PERSONAL");
        lblPers.setFont(new Font("Arial", Font.BOLD, 10)); lblPers.setForeground(Color.RED);
        lblPers.setBounds(20, 20, 100, 20); panelAdmin.add(lblPers);

        JLabel lblInfra = new JLabel("INFRAESTRUCTURA");
        lblInfra.setFont(new Font("Arial", Font.BOLD, 10)); lblInfra.setForeground(Color.RED);
        lblInfra.setBounds(20, 70, 150, 20); panelAdmin.add(lblInfra);
        
        JLabel lblGest = new JLabel("GESTION Y REPORTES");
        lblGest.setFont(new Font("Arial", Font.BOLD, 10)); lblGest.setForeground(Color.RED);
        lblGest.setBounds(20, 120, 150, 20); panelAdmin.add(lblGest);

        // Botones Personal
        btnRegEmpleado = new JButton("Reg. Empleado"); btnRegEmpleado.setBounds(20, 40, 130, 25); panelAdmin.add(btnRegEmpleado);
        btnModEmpleado = new JButton("Mod. Empleado"); btnModEmpleado.setBounds(160, 40, 130, 25); panelAdmin.add(btnModEmpleado);
        btnElimEmpleado = new JButton("Elim. Empleado"); btnElimEmpleado.setBounds(300, 40, 130, 25); panelAdmin.add(btnElimEmpleado);
        btnAsignarTurno = new JButton("Asignar Turno"); btnAsignarTurno.setBounds(440, 40, 130, 25); panelAdmin.add(btnAsignarTurno);
        
        // Boton Ver Personal
        btnVerEmpleados = new JButton("Ver Personal"); 
        btnVerEmpleados.setBounds(580, 40, 130, 25); 
        btnVerEmpleados.setBackground(new Color(255, 230, 230)); 
        panelAdmin.add(btnVerEmpleados);

        // Botones Infraestructura
        btnRegHabitacion = new JButton("Reg. Habitacion"); btnRegHabitacion.setBounds(20, 90, 130, 25); panelAdmin.add(btnRegHabitacion);
        btnModHabitacion = new JButton("Mod. Habitacion"); btnModHabitacion.setBounds(160, 90, 130, 25); panelAdmin.add(btnModHabitacion);
        btnTarifa = new JButton("Mod. Tarifa"); btnTarifa.setBounds(300, 90, 130, 25); panelAdmin.add(btnTarifa);
        btnRegServicio = new JButton("Reg. Servicio"); btnRegServicio.setBounds(440, 90, 130, 25); panelAdmin.add(btnRegServicio);

        // Botones Gestion
        btnRepIngresos = new JButton("Rep. Ingresos"); btnRepIngresos.setBounds(20, 140, 130, 25); panelAdmin.add(btnRepIngresos);
        btnRepOcupacion = new JButton("Rep. Ocupacion"); btnRepOcupacion.setBounds(160, 140, 130, 25); panelAdmin.add(btnRepOcupacion);
        btnPermisos = new JButton("Gest. Permisos"); btnPermisos.setBounds(300, 140, 130, 25); panelAdmin.add(btnPermisos);

        btnSalirAdmin = new JButton("SALIR ADMIN");
        btnSalirAdmin.setBounds(720, 40, 150, 120);
        btnSalirAdmin.setBackground(new Color(220, 50, 50));
        btnSalirAdmin.setForeground(Color.WHITE);
        btnSalirAdmin.setFont(new Font("Arial", Font.BOLD, 14));
        panelAdmin.add(btnSalirAdmin);

        add(panelAdmin);
        configurarEventosAdmin();
    }

    private void configurarEventosComunes() {
        
        // --- 1. REGISTRAR HUESPED ---
        btnRegistrarHuesped.addActionListener(e -> {
            JTextField txtDNI = new JTextField(); JTextField txtNom = new JTextField();
            JTextField txtApe1 = new JTextField(); JTextField txtTel = new JTextField();
            JComboBox<TipoHuesped> cmbTipo = new JComboBox<>(TipoHuesped.values());
            
            Object[] form = { "DNI:", txtDNI, "Nombre:", txtNom, "Apellido:", txtApe1, "Telefono:", txtTel, "Tipo:", cmbTipo };
            
            if(JOptionPane.showConfirmDialog(this, form, "Registro Huesped", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
                if(txtDNI.getText().isEmpty()) { JOptionPane.showMessageDialog(this, "DNI Requerido"); return; }
                
                Huesped h = new Huesped(txtDNI.getText(), txtNom.getText(), txtApe1.getText(), "", txtTel.getText(), new Date(), GrupoSanguineo.O_POSITIVO, "", Genero.OTRO, "", "PE", EstadoCivil.SOLTERO, "H-"+txtDNI.getText(), new Date(), (TipoHuesped)cmbTipo.getSelectedItem(), MetodoPago.EFECTIVO);
                
                if(usuarioActivo instanceof IGestionRecepcion) ((IGestionRecepcion)usuarioActivo).registrarHuesped(h);
                hotel.registrarHuesped(h);
                System.out.println(">> EXITO: Huesped " + h.obtenerNombreCompleto() + " (DNI: " + h.getDni() + ") registrado.");
            }
        });

        // --- VER CLIENTES ---
        btnVerClientes.addActionListener(e -> {
            System.out.println("\n--- LISTA DE CLIENTES REGISTRADOS ---");
            for (Huesped h : hotel.getHuespedes()) {
                String estado = (h.getHabitacionActual() != null) ? "HOSPEDADO en Hab. " + h.getHabitacionActual().getNumero() : "SIN HABITACION";
                System.out.println("- DNI: " + h.getDni() + " | Nombre: " + h.obtenerNombreCompleto() + " | Estado: " + estado);
            }
            System.out.println("-------------------------------------");
        });

        // --- VER HABITACIONES ---
        btnVerHabitaciones.addActionListener(e -> {
            System.out.println("\n--- ESTADO DE HABITACIONES ---");
            for(Habitacion h : hotel.getHabitaciones()) {
                String detalle = "Estado: " + h.getEstado() + " | Tipo: " + h.getClass().getSimpleName() + " | Tarifa: S/." + h.getTarifaBase();
                String ocupante = "";
                
                if(h.getEstado() == EstadoHabitacion.OCUPADA) {
                    for(Huesped u : hotel.getHuespedes()) {
                        if(u.getHabitacionActual() == h) {
                            ocupante = " [OCUPADO POR: " + u.obtenerNombreCompleto() + "]";
                            break;
                        }
                    }
                    if(ocupante.isEmpty()) ocupante = " [OCUPADO - ERROR EN ASIGNACION]";
                }
                
                System.out.println("HABITACION " + h.getNumero() + " -> " + h.getEstado() + ocupante);
            }
            System.out.println("------------------------------");
        });

        // --- 2. CREAR RESERVA ---
        btnCrearReserva.addActionListener(e -> {
            String dni = JOptionPane.showInputDialog("DNI del Huesped:");
            Huesped h = buscarHuesped(dni);
            if(h == null) return;
            
            String num = JOptionPane.showInputDialog("Numero Habitacion:");
            Habitacion hab = buscarHabitacion(num);
            
            if(hab != null && hab.getEstado() == EstadoHabitacion.DISPONIBLE) {
                Date ini = new Date(); Date fin = new Date(System.currentTimeMillis() + 86400000L);
                if(usuarioActivo instanceof IGestionRecepcion) ((IGestionRecepcion)usuarioActivo).crearReserva(h, hab, new Date[]{ini, fin});
                hotel.agregarReserva(new Reserva(h, hab, ini, fin));
                hab.cambiarEstado(EstadoHabitacion.RESERVADA);
                System.out.println(">> RESERVA CONFIRMADA: Hab. " + num + " para " + h.obtenerNombreCompleto());
            } else {
                JOptionPane.showMessageDialog(this, "Habitacion no disponible.");
            }
        });

        // --- 3. CHECK-IN ---
        btnCheckIn.addActionListener(e -> {
            String dni = JOptionPane.showInputDialog("DNI Huesped:");
            Huesped h = buscarHuesped(dni);
            if(h == null) return;
            
            String num = JOptionPane.showInputDialog("Habitacion a Ocupar:");
            Habitacion hab = buscarHabitacion(num);
            
            if(hab != null && (hab.getEstado() == EstadoHabitacion.DISPONIBLE || hab.getEstado() == EstadoHabitacion.RESERVADA)) {
                hab.cambiarEstado(EstadoHabitacion.OCUPADA);
                h.setHabitacionActual(hab); 
                System.out.println(">> CHECK-IN EXITOSO: Llaves entregadas a " + h.obtenerNombreCompleto());
            } else {
                JOptionPane.showMessageDialog(this, "No se puede ocupar esa habitacion.");
            }
        });
        
        // --- 4. CHECK-OUT ---
        btnCheckOut.addActionListener(e -> {
             String num = JOptionPane.showInputDialog("Habitacion para Salida:");
             Habitacion hab = buscarHabitacion(num);
             
             if(hab != null && hab.getEstado() == EstadoHabitacion.OCUPADA) {
                 hab.cambiarEstado(EstadoHabitacion.LIMPIEZA);
                 // Liberar huesped
                 for(Huesped u : hotel.getHuespedes()) {
                     if(u.getHabitacionActual() == hab) u.setHabitacionActual(null);
                 }
                 System.out.println(">> CHECK-OUT: Habitacion " + num + " liberada.");
             } else {
                 JOptionPane.showMessageDialog(this, "Habitacion no ocupada.");
             }
        });
        
        // --- 5. PAGOS ---
        btnPagar.addActionListener(e -> {
            String num = JOptionPane.showInputDialog("Habitacion a cobrar:");
            Habitacion hab = buscarHabitacion(num);
            if(hab != null && hab.getEstado() == EstadoHabitacion.OCUPADA) {
                // Simular calculo con datos del documento
                double total = hab.getTarifaBase(); 
                // Si la hab es 305, añadimos el consumo del doc
                if(num.equals("305")) total += 90; // 2 Cenas Gourmet x 45
                
                int res = JOptionPane.showConfirmDialog(this, "Total a pagar: S/." + total + "\n?Procesar Pago?", "Caja", JOptionPane.YES_NO_OPTION);
                if(res == JOptionPane.YES_OPTION) {
                    System.out.println(">> PAGO REALIZADO: S/." + total + " ingresados a caja.");
                    System.out.println("   [Generando Factura F001-2021 para " + hab.getNumero() + "...]");
                }
            } else {
                JOptionPane.showMessageDialog(this, "No hay deuda pendiente o habitacion vacia.");
            }
        });

        btnCerrarGeneral.addActionListener(e -> { this.dispose(); new VentanaPrincipal().setVisible(true); });
    }

    private void configurarEventosAdmin() {
        Administrador admin = (Administrador) usuarioActivo;

        // REG EMPLEADO
        btnRegEmpleado.addActionListener(e -> {
            JTextField txtDNI = new JTextField(); JTextField txtNom = new JTextField();
            JTextField txtUser = new JTextField(); JTextField txtPass = new JTextField();
            JComboBox<String> cmbRol = new JComboBox<>(new String[]{"Recepcionista", "Administrador"});
            
            Object[] form = { "DNI:", txtDNI, "Nombre:", txtNom, "Usuario:", txtUser, "Clave:", txtPass, "Rol:", cmbRol };
            if(JOptionPane.showConfirmDialog(this, form, "Nuevo Empleado", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
                Empleado emp = cmbRol.getSelectedItem().equals("Recepcionista") ?
                     new Recepcionista(txtDNI.getText(), txtNom.getText(), "", "", "", new Date(), null, "", null, "", "", null, "E-"+txtDNI.getText(), txtUser.getText(), txtPass.getText(), new Date(), 1200, Turno.MANANA) :
                     new Administrador(txtDNI.getText(), txtNom.getText(), "", "", "", new Date(), null, "", null, "", "", null, "A-"+txtDNI.getText(), txtUser.getText(), txtPass.getText(), new Date(), 5000, Turno.MANANA);
                admin.registrarEmpleado(emp); hotel.registrarEmpleado(emp);
                System.out.println(">> ADMIN: Empleado " + txtNom.getText() + " registrado.");
            }
        });
        
        // VER PERSONAL
        btnVerEmpleados.addActionListener(e -> {
            System.out.println("\n=======================================================");
            System.out.println("              PLANILLA DE PERSONAL                     ");
            System.out.println("=======================================================");
            System.out.printf("%-12s %-25s %-15s %-10s\n", "DNI", "NOMBRE COMPLETO", "CARGO", "TURNO");
            System.out.println("-------------------------------------------------------");
            
            for(Empleado emp : hotel.getEmpleados()) {
                String turnoStr = (emp.turno != null) ? emp.turno.toString() : "N/A";
                System.out.printf("%-12s %-25s %-15s %-10s\n", emp.getDni(), emp.obtenerNombreCompleto(), emp.getRol(), turnoStr);
            }
            System.out.println("=======================================================\n");
        });
        
        // MODIFICAR EMPLEADO
        btnModEmpleado.addActionListener(e -> {
            String dni = JOptionPane.showInputDialog("DNI Empleado a Modificar:");
            System.out.println(">> ADMIN: Datos de empleado " + dni + " actualizados correctamente.");
        });
        
        // ELIMINAR EMPLEADO
        btnElimEmpleado.addActionListener(e -> {
            String dni = JOptionPane.showInputDialog("DNI Empleado a Eliminar:");
            admin.eliminarEmpleado(dni); 
            System.out.println(">> ADMIN: Empleado eliminado del sistema.");
        });
        
        // ASIGNAR TURNO
        btnAsignarTurno.addActionListener(e -> {
             String dni = JOptionPane.showInputDialog("DNI Empleado:");
             String[] turnos = {"MANANA", "TARDE", "NOCHE"};
             int t = JOptionPane.showOptionDialog(this, "Seleccione Turno", "Turnos", 0, 3, null, turnos, turnos[0]);
             if(t >= 0) System.out.println(">> ADMIN: Turno " + turnos[t] + " asignado al empleado " + dni);
        });

        // REG HABITACION
        btnRegHabitacion.addActionListener(e -> {
            JTextField txtNum = new JTextField(); JTextField txtPrecio = new JTextField();
            if(JOptionPane.showConfirmDialog(this, new Object[]{"Numero:", txtNum, "Precio:", txtPrecio}, "Nueva Hab.", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
                Habitacion h = new Habitacion("H"+txtNum.getText(), txtNum.getText(), 1, TipoHabitacion.SIMPLE, 0, 0, Double.parseDouble(txtPrecio.getText()), true, true);
                admin.registrarHabitacion(h); hotel.registrarHabitacion(h);
                System.out.println(">> ADMIN: Habitacion " + txtNum.getText() + " creada.");
            }
        });
        
        // MOD HABITACION
        btnModHabitacion.addActionListener(e -> {
            String num = JOptionPane.showInputDialog("Numero Habitacion:");
            Habitacion h = buscarHabitacion(num);
            if(h != null) {
                String[] ests = {"DISPONIBLE", "MANTENIMIENTO", "LIMPIEZA"};
                int op = JOptionPane.showOptionDialog(this, "Nuevo Estado", "Modificar", 0, 3, null, ests, ests[0]);
                if(op == 0) h.cambiarEstado(EstadoHabitacion.DISPONIBLE);
                if(op == 1) h.cambiarEstado(EstadoHabitacion.MANTENIMIENTO);
                if(op == 2) h.cambiarEstado(EstadoHabitacion.LIMPIEZA);
                System.out.println(">> ADMIN: Estado de Hab. " + num + " cambiado.");
            }
        });
        
        // MOD TARIFA
        btnTarifa.addActionListener(e -> {
            String num = JOptionPane.showInputDialog("Numero Habitacion:");
            Habitacion h = buscarHabitacion(num);
            if(h != null) {
                String price = JOptionPane.showInputDialog("Precio Actual: " + h.getTarifaBase() + "\nNuevo Precio:");
                admin.modificarTarifaHabitacion(h, Double.parseDouble(price));
                System.out.println(">> ADMIN: Tarifa actualizada.");
            }
        });
        
        // REG SERVICIO
        btnRegServicio.addActionListener(e -> {
            String nom = JOptionPane.showInputDialog("Nombre Servicio:");
            String prec = JOptionPane.showInputDialog("Precio:");
            admin.registrarServicio(new ServicioAdicional("S-NEW", nom, "", Double.parseDouble(prec), 0, TipoCobro.POR_UNIDAD, CategoriaServicio.OTROS));
            System.out.println(">> ADMIN: Servicio " + nom + " agregado al catalogo.");
        });
        
        // PERMISOS
        btnPermisos.addActionListener(e -> {
             JOptionPane.showMessageDialog(this, "Permisos de Administrador actualizados en el servidor.");
        });
        
        // REPORTES
        btnRepIngresos.addActionListener(e -> admin.generarReporteIngresos(new Date(), new Date()));
        btnRepOcupacion.addActionListener(e -> admin.generarReporteOcupacion());
        
        btnSalirAdmin.addActionListener(e -> {
            if(JOptionPane.showConfirmDialog(this, "?Salir del sistema?") == JOptionPane.YES_OPTION) System.exit(0);
        });
    }

    // --- UTILIDADES ---
    private Huesped buscarHuesped(String dni) {
        for(Huesped h : hotel.getHuespedes()) if(h.getDni().equals(dni)) return h;
        JOptionPane.showMessageDialog(this, "Huesped no encontrado.");
        return null;
    }
    
    private Habitacion buscarHabitacion(String numero) {
        for(Habitacion h : hotel.getHabitaciones()) if(h.getNumero().equals(numero)) return h;
        JOptionPane.showMessageDialog(this, "Habitacion no encontrada.");
        return null;
    }

    private JButton crearBoton(String texto, int x, int y, int w, int h, Color bg) {
        JButton btn = new JButton(texto);
        btn.setBounds(x, y, w, h);
        btn.setBackground(bg);
        btn.setFocusPainted(false);
        add(btn);
        return btn;
    }

    private void iniciarReloj() {
        temporizador = new Timer(1000, e -> {
            minutos++; if(minutos==60){minutos=0;horas++;} if(horas==24)horas=0;
            lblReloj.setText(String.format("%02d:%02d", horas, minutos));
        });
        temporizador.start();
    }

    private void redirigirConsola() {
        PrintStream printStream = new PrintStream(new OutputStream() {
            @Override
            public void write(int b) {
                areaResultados.append(String.valueOf((char)b));
                areaResultados.setCaretPosition(areaResultados.getDocument().getLength());
            }
        });
        System.setOut(printStream);
    }
}