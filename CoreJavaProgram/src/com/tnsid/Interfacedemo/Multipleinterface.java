package com.tnsid.Interfacedemo;

interface Camera{
	void takephoto();
}
interface MusicPlayer{
	void playmusic();
}
class Smartphone implements Camera,MusicPlayer{

	@Override
	public void playmusic() {
	     System.out.println("Background music");
	}

	@Override
	public void takephoto() {
		System.out.println("Clicking Photos!");
		
	}
	
}

public class Multipleinterface {
	public static void main(String[] args) {
		
	Smartphone s=new Smartphone();
	s.playmusic();
	s.takephoto();

}
}
