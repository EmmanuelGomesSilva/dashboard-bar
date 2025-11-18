package br.com.emmanuel.dashboard_boteco.utils;


import br.com.emmanuel.dashboard_boteco.enums.CategoriaItem;


public class ValidacaoUtil {

    //------------------------Validação para Cliente---------------------------

    public static void maiorIdade(Byte value, String responsavel,  String message){
        if (value < 18 && responsavel == null){
            throw new RuntimeException(message);
        }

    }

    //------------------------Validação para Pedido---------------------------

    public static void BedidaAlcoolica(Enum<?> value, Byte idade, String message){
        if (value == CategoriaItem.BEBIDA_ALCOOLICA && idade < 18){
            throw new RuntimeException(message);
        }
    }


    //------------------------Validação para Mesa---------------------------

    public static void validarMesa(Short value, String message){
        if (value != null || value <= 0){
            throw new RuntimeException(message);
        }
    }

    //------------------------Validação para PedidoItem---------------------------

    public static void quantidadeNulaOuNegativa(Short value, String message){
        if (value == null || value <= 0){
            throw new RuntimeException(message);
        }
    }



}
