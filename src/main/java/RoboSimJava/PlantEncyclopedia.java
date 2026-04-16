package RoboSimJava;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.*;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;

public class PlantEncyclopedia extends JFrame {

    // Хранилище данных о растениях
    private static class PlantInfo {
        String name;
        String description;
        String imagePath;
        String scientificName;
        String family;
        String origin;

        PlantInfo(String name, String scientificName, String family, String origin,
                  String description, String imagePath) {
            this.name = name;
            this.scientificName = scientificName;
            this.family = family;
            this.origin = origin;
            this.description = description;
            this.imagePath = imagePath;
        }
    }

    private final Map<String, PlantInfo> plants = new LinkedHashMap<>();
    private JList<String> plantList;
    private JLabel imageLabel;
    private JTextArea infoArea;
    private JLabel nameLabel;
    private JLabel scientificLabel;
    private JLabel familyLabel;
    private JLabel originLabel;

    public PlantEncyclopedia() {
        setTitle("Энциклопедия растений");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        initPlantData();

        // Заголовок
        JLabel headerLabel = new JLabel("Энциклопедия растений", SwingConstants.CENTER);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 24));
        headerLabel.setBorder(new EmptyBorder(10, 0, 10, 0));
        add(headerLabel, BorderLayout.NORTH);

        // Основная панель с разделителем
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setDividerLocation(250);
        splitPane.setResizeWeight(0.3);

        // Левая панель - список растений
        JPanel leftPanel = createListPanel();
        splitPane.setLeftComponent(leftPanel);

        // Правая панель - информация и фото
        JPanel rightPanel = createInfoPanel();
        splitPane.setRightComponent(rightPanel);

        add(splitPane, BorderLayout.CENTER);

        // Кнопка внизу
        JButton showButton = new JButton("Показать информацию");
        showButton.setFont(new Font("Arial", Font.BOLD, 14));
        showButton.addActionListener(e -> displaySelectedPlant());

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBorder(new EmptyBorder(10, 0, 10, 0));
        buttonPanel.add(showButton);
        add(buttonPanel, BorderLayout.SOUTH);

        // Отображаем первое растение при запуске
        SwingUtilities.invokeLater(() -> {
            plantList.setSelectedIndex(0);
            displaySelectedPlant();
        });
    }

    private void initPlantData() {
        // Путь к папке с изображениями (находится рядом с JAR или в корне проекта)
        String imageDir = System.getProperty("user.dir") + File.separator + "images" + File.separator;

        plants.put("Роза", new PlantInfo(
                "Роза",
                "Rosa",
                "Розоцветные (Rosaceae)",
                "Азия, Европа, Северная Америка",
                "Роза — собирательное название видов и сортов представителей рода Шиповник. " +
                        "Большинство сортов роз получены в результате длительной селекции. " +
                        "Розы — кустарники высотой от 20 см до 2 метров. Цветки разнообразной окраски: " +
                        "от белой до тёмно-красной, есть жёлтые, оранжевые, розовые. " +
                        "Розы широко используются в декоративном садоводстве, парфюмерии и медицине.",
                imageDir + "images/rose.jpg"
        ));

        plants.put("Подсолнух", new PlantInfo(
                "Подсолнух",
                "Helianthus annuus",
                "Астровые (Asteraceae)",
                "Северная Америка",
                "Подсолнечник однолетний — травянистое растение высотой до 3-5 метров. " +
                        "Соцветие — крупная корзинка диаметром 15-50 см, которая поворачивается " +
                        "вслед за солнцем (гелиотропизм). Семена подсолнечника содержат до 50% масла " +
                        "и широко используются в пищевой промышленности. Также подсолнечник — " +
                        "важный медонос и декоративное растение.",
                imageDir + "images/rose.jpg"
        ));

        plants.put("Тюльпан", new PlantInfo(
                "Тюльпан",
                "Tulipa",
                "Лилейные (Liliaceae)",
                "Центральная Азия, Средиземноморье",
                "Тюльпан — многолетнее луковичное растение с крупными цветками разнообразной " +
                        "окраски. Высота растений от 10 до 70 см. Цветение происходит весной. " +
                        "В культуре известно более 3000 сортов тюльпанов, объединённых в 15 классов. " +
                        "Тюльпаны — один из символов Нидерландов, где их выращивание стало " +
                        "национальной традицией.",
                imageDir + "images/rose.jpg"
        ));

        plants.put("Кактус", new PlantInfo(
                "Кактус",
                "Cactaceae",
                "Кактусовые (Cactaceae)",
                "Северная и Южная Америка",
                "Кактусы — многолетние суккулентные растения, приспособленные к жизни " +
                        "в засушливых регионах. Стебли мясистые, сочные, часто шаровидной или " +
                        "цилиндрической формы. Листья редуцированы в колючки, что уменьшает " +
                        "испарение воды. Многие виды цветут крупными яркими цветками. " +
                        "Кактусы популярны как комнатные растения благодаря неприхотливости.",
                imageDir + "images/rose.jpg"
        ));

        plants.put("Лаванда", new PlantInfo(
                "Лаванда",
                "Lavandula",
                "Яснотковые (Lamiaceae)",
                "Средиземноморье, Африка, Индия",
                "Лаванда — вечнозелёный полукустарник высотой 40-100 см с узкими " +
                        "серебристо-зелёными листьями. Цветки мелкие, собраны в колосовидные " +
                        "соцветия, имеют характерный сине-фиолетовый цвет и сильный приятный " +
                        "аромат. Лаванда широко используется в парфюмерии, ароматерапии и " +
                        "кулинарии. Лавандовые поля — популярная туристическая достопримечательность.",
                imageDir + "images/rose.jpg"
        ));
    }

    private JPanel createListPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new TitledBorder("Список растений"));

        DefaultListModel<String> listModel = new DefaultListModel<>();
        for (String plantName : plants.keySet()) {
            listModel.addElement(plantName);
        }

        plantList = new JList<>(listModel);
        plantList.setFont(new Font("Arial", Font.PLAIN, 16));
        plantList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        plantList.setSelectedIndex(0);

        // Обработчик выбора в списке (мгновенное отображение при клике)
        plantList.addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    displaySelectedPlant();
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(plantList);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createInfoPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));

        // Панель с фотографией
        JPanel imagePanel = new JPanel(new BorderLayout());
        imagePanel.setBorder(new TitledBorder("Фотография"));
        imagePanel.setPreferredSize(new Dimension(400, 300));

        imageLabel = new JLabel("Выберите растение", SwingConstants.CENTER);
        imageLabel.setFont(new Font("Arial", Font.ITALIC, 14));
        imagePanel.add(imageLabel, BorderLayout.CENTER);

        // Панель с информацией
        JPanel detailsPanel = new JPanel();
        detailsPanel.setLayout(new BoxLayout(detailsPanel, BoxLayout.Y_AXIS));
        detailsPanel.setBorder(new TitledBorder("Информация о растении"));

        nameLabel = new JLabel();
        nameLabel.setFont(new Font("Arial", Font.BOLD, 18));
        nameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        scientificLabel = new JLabel();
        scientificLabel.setFont(new Font("Arial", Font.ITALIC, 14));
        scientificLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        familyLabel = new JLabel();
        familyLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        originLabel = new JLabel();
        originLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        infoArea = new JTextArea();
        infoArea.setEditable(false);
        infoArea.setLineWrap(true);
        infoArea.setWrapStyleWord(true);
        infoArea.setFont(new Font("Arial", Font.PLAIN, 13));
        infoArea.setBackground(panel.getBackground());
        infoArea.setAlignmentX(Component.LEFT_ALIGNMENT);

        detailsPanel.add(nameLabel);
        detailsPanel.add(Box.createVerticalStrut(5));
        detailsPanel.add(scientificLabel);
        detailsPanel.add(Box.createVerticalStrut(3));
        detailsPanel.add(familyLabel);
        detailsPanel.add(Box.createVerticalStrut(3));
        detailsPanel.add(originLabel);
        detailsPanel.add(Box.createVerticalStrut(10));
        detailsPanel.add(new JLabel("Описание:"));
        detailsPanel.add(Box.createVerticalStrut(5));

        JScrollPane infoScroll = new JScrollPane(infoArea);
        infoScroll.setPreferredSize(new Dimension(400, 150));
        infoScroll.setAlignmentX(Component.LEFT_ALIGNMENT);
        detailsPanel.add(infoScroll);

        // Размещаем фото сверху, информацию снизу
        panel.add(imagePanel, BorderLayout.NORTH);
        panel.add(detailsPanel, BorderLayout.CENTER);

        return panel;
    }

    private void displaySelectedPlant() {
        String selectedPlant = plantList.getSelectedValue();
        if (selectedPlant == null) {
            return;
        }

        PlantInfo info = plants.get(selectedPlant);
        if (info == null) {
            return;
        }

        // Обновляем текстовую информацию
        nameLabel.setText(info.name);
        scientificLabel.setText("Научное название: " + info.scientificName);
        familyLabel.setText("Семейство: " + info.family);
        originLabel.setText("Происхождение: " + info.origin);
        infoArea.setText(info.description);
        infoArea.setCaretPosition(0);

        // Загружаем и отображаем изображение
        ImageIcon icon = loadImage(info.imagePath);
        if (icon != null) {
            // Масштабируем изображение под размер label
            Image scaledImage = icon.getImage().getScaledInstance(380, 250, Image.SCALE_SMOOTH);
            imageLabel.setIcon(new ImageIcon(scaledImage));
            imageLabel.setText("");
        } else {
            imageLabel.setIcon(null);
            imageLabel.setText("[Изображение не найдено: " + info.imagePath + "]");
        }
    }

    private ImageIcon loadImage(String path) {
        try {
            File file = new File(path);
            if (file.exists()) {
                return new ImageIcon(path);
            }
            // Пробуем загрузить из resources
            String fileName = new File(path).getName();
            java.net.URL resource = getClass().getResource("/images/" + fileName);
            if (resource != null) {
                return new ImageIcon(resource);
            }
        } catch (Exception e) {
            System.err.println("Ошибка загрузки изображения: " + e.getMessage());
        }
        return null;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new PlantEncyclopedia().setVisible(true);
        });
    }
}
