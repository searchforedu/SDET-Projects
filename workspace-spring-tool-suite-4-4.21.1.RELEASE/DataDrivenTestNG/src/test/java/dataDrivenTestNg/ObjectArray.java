package dataDrivenTestNg;

public class ObjectArray {

	public static void main(String[] args) {
// 2 Day Object Array is used when we want to interact with data that is having rows and coloumns
		
		int rowsize =2;
		int cellsize=2;
		Object [][] data =new Object[rowsize][cellsize];
		
		data[0][0]=4;
		data[0][1]=6;
		data[1][0]=8;
		data[1][1]=2;
		
		
		for(int i=0; i<rowsize;i++)
		{
			for(int j=0;j<cellsize; j++)
			{
				System.out.println(data[i][j]);
			}
		}
	}
}

	


