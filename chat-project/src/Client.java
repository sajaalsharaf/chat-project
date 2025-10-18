import java.io.*;
import BufferedReader;
import BufferedWriter;
import InputStreamReader;
import OutputStreamWriter;
import java.net.Socket;
import java.util.Scanner;

public class Client {
	
	public static void main(String[] args) {
	Socket socket =null;
	BufferedReader br=null;
	BufferedWriter bw=null;
	InputStreamReader isr=null;
	OutputStreamWriter osw=null;
	
	try {
		socket = new Socket(host, port);
		isr = new InputStreamReader(socket.getInputStream());
		osw = new OutputStreamWriter(socket.getOutputStream());
		bw = new BufferedWriter(osw);
		br = new BufferedReader(isr);
		
		Scanner scanner = new Scanner(System.in);
		
		while(true) {
			String msg = scanner.nextLine();
			
			bw.write(msg);
			bw.newLine();
			bw.flush();
			
			System.out.println("Server: " + br.readLine());
			if(msg.equalsIgnoreCase("BYE"){
				break;
			}
			finally {
				try{
					if(socket !=null) {
						socket.close();
					}
					if(bw !=null)
					{
						bw.close();
					}
					if(isr != null) {
						isr.close();
					}
					if(osw != null) {
						osw.close();
					}
					if(br != null) {
						br.close();
					}
				}
			}
		}
	}
}
}
