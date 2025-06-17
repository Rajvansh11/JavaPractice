package BuilderPattern;

public class PersonBuilderTesting {
    private String fname;
    private String lname;
    private int age;
/*
the below class highlights the Builder pattern ,widely used to build objects in java
 */
    PersonBuilderTesting(String fn, String ln, int a) {
        fname = fn;
        lname = ln;
        age = a;
    }

    public static PersonBuilder builder() {
        return new PersonBuilder();
    }

    public static class PersonBuilder {
        private String fn;
        private String ln;
        private int a;

        public PersonBuilder fname(String fn_) {
            this.fn = fn_;
            return this;
        }

        public PersonBuilder lname(String ln_) {
            this.ln = ln_;
            return this;
        }

        public PersonBuilder age(int a_) {
            this.a = a_;
            return this;
        }

        public PersonBuilderTesting build() {
            return new PersonBuilderTesting(this.fn, this.ln, this.a);
        }
    }
}