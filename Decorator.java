public class Decorator {
    public static void main(String[] args) {
        DataSource text = new FileDataSource("Проверка декоратора");
        text = new UpperCaseDecorator(new TrimDecorator(text));

        System.out.println(text.readData());
    }
}

interface DataSource {
    String readData();
}

class FileDataSource implements DataSource {
    private String data;

    public FileDataSource(String data) {
        this.data = data;
    }

    @Override
    public String readData() {
        return data;
    }
}

class DataSourceDecorator implements DataSource {
    protected DataSource dataSource;

    public DataSourceDecorator(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public String readData() {
        return dataSource.readData();
    }
}

class TrimDecorator extends DataSourceDecorator {
    public TrimDecorator(DataSource dataSource) {
        super(dataSource);
    }

    @Override
    public String readData() {
        return super.readData().replaceAll("\\s+", "");
    }
}

class UpperCaseDecorator extends DataSourceDecorator {
    public UpperCaseDecorator(DataSource dataSource) {
        super(dataSource);
    }

    @Override
    public String readData() {
        return super.readData().toUpperCase();
    }
}
