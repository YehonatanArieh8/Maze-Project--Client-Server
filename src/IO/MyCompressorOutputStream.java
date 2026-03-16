package IO;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;


public class MyCompressorOutputStream extends OutputStream {

    private OutputStream out;

    public MyCompressorOutputStream(OutputStream out) throws IOException {
        this.out = out;

    }
    @Override
    public void write(int b) throws IOException {
        out.write(b);
    }

    public void write(byte[] bArr) throws IOException {

        int sumOfZero = 0;
        int sumOfOne = 0;
        //write to out the maze information: number of columns, number of rows etc..
        for ( int i = 0; i < 6; i++) {
            int temp = bArr[i] & (0xff);
            write(temp);
        }
        int i = 6;
        while(i < bArr.length) {
            int flag = 0;
            while(i < bArr.length && bArr[i] == 0) {
                sumOfZero = sumOfZero + 1;
                i++;
                flag = 1;
                if(sumOfZero >= 255)
                    break;
            }
            write(sumOfZero);
            sumOfZero = 0;
            while(i < bArr.length && bArr[i] == 1) {
                sumOfOne = sumOfOne + 1;
                i++;
                flag = 1;
                if(sumOfOne >= 255)
                    break;
            }
            write(sumOfOne);
            sumOfOne = 0;
            if(flag == 0)
                i++;
        }
    }
}