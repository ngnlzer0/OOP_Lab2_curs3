package org.example.model;

public class Plane {
    private String id;
    private String model;
    private String origin;
    private Chars chars;
    private Parameters parameters;
    private long price;

    // Обов'язково ініціалізуємо вкладені об'єкти, щоб уникнути NullPointer при парсингу
    public Plane() {
        this.chars = new Chars();
        this.parameters = new Parameters();
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public String getOrigin() { return origin; }
    public void setOrigin(String origin) { this.origin = origin; }

    public Chars getChars() { return chars; }
    public void setChars(Chars chars) { this.chars = chars; }

    public Parameters getParameters() { return parameters; }
    public void setParameters(Parameters parameters) { this.parameters = parameters; }

    public long getPrice() { return price; }
    public void setPrice(long price) { this.price = price; }

    @Override
    public String toString() {
        return "\nPlane #" + id +
                "\n\tModel: " + model + " (" + origin + ")" +
                "\n\t" + chars +
                "\n\tParams: " + parameters +
                "\n\tPrice: " + price;
    }
}