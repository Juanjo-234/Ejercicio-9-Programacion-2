class triangulo{

float lado1;
float lado2;
float lado3;

public triangulo(float lado1, float lado2, float lado3){

    this.lado1 = lado1;
    this.lado2 = lado2;
    this.lado3 = lado3;
}

public boolean esValido() {
        return (lado1 + lado2 > lado3) &&
               (lado1 + lado3 > lado2) &&
               (lado2 + lado3 > lado1);
}


float calcularPerímetro(){
    if(esValido()){

     return lado1 + lado2 + lado3;
    }
    return lado1;

}

String determinarTipo(){

    if(lado1 == lado2 && lado2 ==lado3){
        return "Equilatero";
    }
    if (lado1 == lado2 || lado1 == lado3 || lado2 == lado3) {
        return "Isóseceles";
    }else{
        return "Escaleno";
}
}

void mostrarResultados(){
    System.out.println("==============");
    System.out.println("Tipo :" + determinarTipo());
    System.out.println("Perímetro: " + calcularPerímetro());
}

public static void main(String[] args) {
    triangulo t1 = new triangulo(5, 5, 5);
    triangulo t2 = new triangulo(2, 3, 1);
    triangulo t3 = new triangulo(1, 7 ,4);


    t1.determinarTipo();
    t1.calcularPerímetro();
    t1.mostrarResultados();

    t2.determinarTipo();
    t2.calcularPerímetro();
    t2.mostrarResultados();

    t3.calcularPerímetro();
    t3.determinarTipo();
    t3.mostrarResultados();

}
}
