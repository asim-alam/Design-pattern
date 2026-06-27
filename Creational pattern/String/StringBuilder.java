class MyStringBuilder {
    private String text = "";

    public MyStringBuilder append(String value) {
        text = text + value;
        return this;
    }

    public MyStringBuilder appendLine(String value) {
        text = text + value + "\n";
        return this;
    }

    public String build() {
        return text;
    }
}

class Main {
    public static void main(String[] args) {

        String result = new MyStringBuilder()
                .appendLine("Hello")
                .appendLine("Welcome to Java")
                .appendLine("This is Builder Pattern")
                .append("Final")
                .append("know")
                .build();
        System.out.println(result);
    }
}