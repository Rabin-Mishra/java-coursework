// ---- abstract products ----
interface Button  { void render(); }
interface TextBox { void render(); }

// ---- light family ----
class LightButton implements Button {
    public void render() { System.out.println("[ Login ]  white button"); }
}
class LightTextBox implements TextBox {
    public void render() { System.out.println("|______|   white text box"); }
}

// ---- dark family ----
class DarkButton implements Button {
    public void render() { System.out.println("[ Login ]  black button"); }
}
class DarkTextBox implements TextBox {
    public void render() { System.out.println("|______|   black text box"); }
}

// ---- abstract factory: creates a FAMILY of related products ----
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

// ---- client: knows only the interfaces ----
class LoginForm {
    private final TextBox user;
    private final Button login;

    LoginForm(ThemeFactory f) {
        user  = f.createTextBox();
        login = f.createButton();
    }
    void show() { user.render(); login.render(); }
}

public class AbstractFactoryDemo {
    public static void main(String[] args) {
        String theme = args.length > 0 ? args[0] : "light";
        ThemeFactory f = theme.equals("dark") ? new DarkThemeFactory()
                                              : new LightThemeFactory();
        System.out.println("Theme: " + theme);
        new LoginForm(f).show();
    }
}
