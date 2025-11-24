
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Lapiz
 */
public class CariArray {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        System.out.println("## Program java pencarian array");
        System.out.println("===================================");
        System.out.println();
        
        int[] arr = new int[100];
        int arr_count, i, num;
        
        System.out.print("input jumlah element array: ");
        arr_count = input.nextInt();
        
        System.out.println("input "+arr_count+" angka (dipisahkan dengan enter): ");
        System.out.println();
        
        //simpan setiap angka yang diimput ke dalam array 
        for(i = 0; i < arr_count; i++){
            arr[i] = input.nextInt();
            }
        
        System.out.println();
        
        System.out.println("Input angka yang akan dicari: ");
        num = input.nextInt();
        
        
        // proses pencarian array
        for(i = 0; i < arr_count; i++){
            
            if(arr[i] == num){
                System.out.println("Angka ditemukan pada index ke-"+i);
                break;
        }
        }
    
    if(i == arr_count){
    System.out.println("Angka tidak ditemukan");
    
    }
    
   System.out.println(); 
   
    }

}