package Acess_Modifiers;

class ObjectDemo {
    int num1;
    int num2;
    ObjectDemo(int num1,int num2){
        this.num1=num1;
        this.num2=num2;
    }

    @Override
    public int hashCode() {
        return 5;
    }

    @Override
    public boolean equals(Object obj) {
        return this.num1 == ((ObjectDemo)obj).num1;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override
    public String toString() {
        return "lov u";
    }

    public ObjectDemo() {
        super();
    }

    @Override
    protected void finalize() throws Throwable {
        super.finalize();
    }
}
