class Query {
    private String table;
    private String columns;
    private String condition;

    private Query(Builder builder) {
        this.table = builder.table;
        this.columns = builder.columns;
        this.condition = builder.condition;
    }

    public String toSql() {
        return "SELECT " + columns + " FROM " + table + " WHERE " + condition + ";";
    }

    static class Builder {
        private String table;
        private String columns = "*";
        private String condition = "1=1";

    public Builder select(String columns) {
     this.columns = columns;
     return this;
   }

    public Builder from(String table) {
            this.table = table;
            return this;
        }

    public Builder where(String condition) {
            this.condition = condition;
            return this;
        }

    public Query build() {
            return new Query(this);
        }
    }
}

class Main {
    public static void main(String[] args) {
        Query query = new Query.Builder()
                .select("name, age")
                .from("users")
                .where("age > 18")
                .build();

        System.out.println(query.toSql());
    }
}