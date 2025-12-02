class A{
    public int a;
    public int prity(){
        return 4;
    }
    public void meth2(){
        System.out.println("i m method 2 of class A");
    }

  }  
  class B extends A{
    public void meth2(){
        System.out.println("i m method 2 of class B ");
    }
  }
  public void Super1{
  A a = new A();
  a.meth2();

  B b = new B();
  b.meth2();
  }

