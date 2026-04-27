import models.Eletronico;
import models.Livro;
import models.Produto;
import models.Roupa;

void main() {
    Produto produto1 =  new Produto();

    Produto produto2= new Produto();

    Eletronico eletronico1= new Eletronico();

    Eletronico eletronico2=new Eletronico();

    Roupa roupa1=new Roupa();

    Roupa roupa2=new Roupa();

    Livro livro1=new Livro();

    Livro livro2=new Livro();

    produto1.setNome("Embalador");
    produto2.setNome("Pano de prato");
    eletronico1.setNome("Computador");
    eletronico2.setNome("ventilador");
    roupa1.setNome("Calça");
    roupa2.setNome("bermuda");
    livro1.setNome("Um duque a paisana");
    livro2.setNome("Os cinco aneis");

    produto1.setPreco(21);
    produto2.setPreco(12);
    eletronico1.setPreco(4000);
    eletronico2.setPreco(400);
    roupa1.setPreco(80);
    roupa2.setPreco(44);
    livro1.setPreco(40);
    livro2.setPreco(50);

    produto1.setCodigodebarra("e3rur984rur9rr4r84");
    produto2.setCodigodebarra("3e93ri4ri40r9i4ti59");
    eletronico1.setCodigodebarra("fdidsjfofijfrfos39403");
    eletronico2.setCodigodebarra("sdade3r44r4r4r");
    roupa1.setCodigodebarra("dsfjweeofsj4943r48384r9");
    roupa2.setCodigodebarra("fr4940r4094r4ir0e3u");
    livro1.setCodigodebarra("49r9f8r5jg86jh5690hk950s0s");
    livro2.setCodigodebarra("23e240r9i490r34ri0r4");

    eletronico1.setMarca("Possitivo");
    eletronico2.setMarca("Panassonic");

    eletronico1.setVoltagem("110");
    eletronico2.setVoltagem("220");

    livro1.setAltor("sabrina jefferies");
    livro2.setAltor("Musashi");

    livro1.setIsbn("ri4r0i439r4");
    livro2.setIsbn("33eu298e3ue8");

    roupa1.setTamanho("GG");
    roupa2.setTamanho("G");

    roupa1.setMaterial("lan");
    roupa2.setMaterial("plastico");

    System.out.println("Produto Generico \n");
    produto1.exibirDetalhes();
    System.out.println("\n");
    produto2.exibirDetalhes();
    System.out.println("\n");

    System.out.println("Eletronicos \n");
    eletronico1.exibirDetalhes();
    System.out.println("\n");
    eletronico2.exibirDetalhes();
    System.out.println("\n");

    System.out.println("Livros \n");
    livro1.exibirDetalhes();
    System.out.println("\n");
    livro2.exibirDetalhes();
    System.out.println("\n");

    System.out.println("Roupas \n");
    roupa1.exibirDetalhes();
    System.out.println("\n");
    roupa2.exibirDetalhes();
    System.out.println("\n");




}
