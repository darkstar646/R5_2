
public class Circle extends MyFrame2 {

    public void fillOvalWithBorder(int x, int y, int r, int w) {
        // TODO: 枠線がある円(塗りつぶし有り)を描画
    	setColor(0,0,0);
    	fillOval(x,y,2*r,2*r);
    	setColor(255,255,255);	
    	fillOval(x+w,y+w,2*(r-w),2*(r-w));
    }

    public void run() {
       // TODO: fillOvalWithBorder メソッドを呼び出す
    	int n=2+3;
    	for(int i=0; i<n; i++) {
    		fillOvalWithBorder(45*i+20 ,80 ,20, i+1);
    	}
    }

    public static void main(String[] args) {
        new Circle();
    }

}