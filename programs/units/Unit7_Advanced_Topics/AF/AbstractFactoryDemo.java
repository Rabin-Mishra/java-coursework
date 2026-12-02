// Abstract products
interface Button  { void render(); }
interface TextBox { void render(); }

// Family 1: Light theme
class LightButton implements Button {
    public void render() { System.out.println("[ Login ]   light button (white, blue text)"); }
}
class LightTextBox implements TextBox {
    public void render() { System.out.println("|______|    light text box"); }
}
// Family 2: Dark theme
class DarkButton implements Button {
    public void render() { System.out.println("[ Login ]   dark button (black, yellow text)"); }
}
class DarkTextBox implements TextBox {
    public void render() { System.out.println("|######|    dark text box"); }
}

// Abstract factory + concrete factories
interface ThemeFactory {
    Button createButton();
    TextBox createTextBox();
}
class LightThemeFactory implements ThemeFactory {
    public Button createButton()   { return new LightButton(); }
    public TextBox createTextBox() { return new LightTextBox(); }
}
class DarkThemeFactory implements ThemeFactory {
    public Button createButton()   { return new DarkButton(); }
    public TextBox createTextBox() { return new DarkTextBox(); }
}

// Client: knows only the interfaces
class LoginForm {
    private final Button button;
    private final TextBox box;
    LoginForm(ThemeFactory f) {                   // one factory -> matching family
        button = f.createButton();
        box = f.createTextBox();
    }
    void show() { box.render(); button.render(); }
}

public class AbstractFactoryDemo {
    public static void main(String[] args) {
        String theme = args.length > 0 ? args[0] : "light";
        ThemeFactory factory = theme.equals("dark") ? new DarkThemeFactory()
                                                    : new LightThemeFactory();
        System.out.println("Theme: " + theme);
        new LoginForm(factory).show();
    }
}
