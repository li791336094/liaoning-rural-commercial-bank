package com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.pdfsign;

import java.util.ArrayList;
import java.util.List;
 
import com.itextpdf.text.Image;
import com.itextpdf.text.pdf.PdfReader;
 
public class PDFParameters {
	private String srcFile;
	private String signPdfFile;
	
	private byte[] passwd;
	
	private List<ImageObject> imageList = new ArrayList<ImageObject>();
	
	private List<PdfSignObject> pdfSignList = new ArrayList<PdfSignObject>();
	
	public List<ImageObject> getImageList() {
		return imageList;
	}


	public List<PdfSignObject> getPdfSignList() {
		return pdfSignList;
	}

	public PdfReader initPdfReader() throws Exception
	{
		PdfReader reader = null;
		if(passwd ==null)
			reader = new PdfReader(srcFile);
		else
			reader = new PdfReader(srcFile,passwd);
		
		return reader;
	}

	
	
	public String getSrcFile() {
		return srcFile;
	}

	public void setSrcFile(String srcFile) {
		this.srcFile = srcFile;
	}
	
	public String getSignPdfFile() {
		return signPdfFile;
	}

	public void setSignPdfFile(String signPdfFile) {
		this.signPdfFile = signPdfFile;
	}


	public byte[] getPasswd() {
		return passwd;
	}

	public void setPasswd(byte[] passwd) {
		this.passwd = passwd;
	}
	
	public int addImage(String imgFile,int width,int height,int pageNum,int x,int y) throws Exception
	{
		Image img = null;
		try {
			img = Image.getInstance(imgFile);
		}
		catch(Exception e) {
			//return -1;
			throw new Exception(
			"in addImage:: parameter error!");
		}
		addImage(x, y, width, height, pageNum, img);
		return 0;
	}
	
	private void addImage(int x1,int y1,int width,int height,int page,Image image)
	{
		ImageObject imageCoord = new ImageObject(x1, y1, width, height, page, image);
		imageList.add(imageCoord);
	}
	 
	
	/*
	public void addRectangleforSign(int x1,int y1,int x2,int y2,int page,String fieldName,
			Image img,String certName,String certApp,String cert)
	{
		PdfSignObject pdfSign = new PdfSignObject(x1, y1, x2, y2, page, fieldName, img, certName, certApp, cert, null, null, null);
		pdfSignList.add(pdfSign);
	}
	*/
	
	public void addRectangleforSign(int x1,int y1,int x2,int y2,int page,String fieldName,
			Image img,String certName,String certApp,String cert, String hashID,String reason,String location)
	{
		String digestAlg = null;
		if (hashID != null) {
			if (hashID.equals("01"))
				digestAlg = "SHA1";
			else if (hashID.equals("14"))
				digestAlg = "SHA256";
			else if (hashID.equals("13"))
				digestAlg = "SM3";
		}
		PdfSignObject pdfSign = new PdfSignObject(x1, y1, x2, y2, page, fieldName, img, certName, certApp, cert, digestAlg,reason,location);
		pdfSignList.add(pdfSign);
	}
	
	public class ImageObject
	{
		private int x1;
		
		private int y1;
		
		private int width;
		
		private int height;
		
		private int page;
		
		private Image image;
		
		public ImageObject(int x1, int y1, int width, int height, int page, Image image) {
			super();
			this.x1 = x1;
			this.y1 = y1;
			this.width = width;
			this.height = height;
			this.page = page;
			this.image = image;
		}
		
		public int getX1() {
			return x1;
		}
		public void setX1(int x1) {
			this.x1 = x1;
		}
		public int getY1() {
			return y1;
		}
		public void setY1(int y1) {
			this.y1 = y1;
		}
		
		public int getWidth() {
			return width;
		}

		public void setWidth(int width) {
			this.width = width;
		}

		public int getHeight() {
			return height;
		}

		public void setHeight(int height) {
			this.height = height;
		}

		public int getPage() {
			return page;
		}
		public void setPage(int page) {
			this.page = page;
		}
		public Image getImage() {
			return image;
		}
		public void setImage(Image image) {
			this.image = image;
		}
	}

	public class PdfSignObject
	{
		private int signX1;
		
		private int signY1;
		
		private int signX2;
		
		private int signY2;
		
		private int signPage;
		
		private String signFieldName;
		
		private Image signImg;
		
		private String certName;
		
		private String certApp;
		
		private String cert;
		
		private String signDigestAlg;


		private String reason;
		private String location;
		
		public PdfSignObject(int signX1, int signY1, int signX2, int signY2,
				int signPage, String signFieldName, Image signImg, String certName,
				String certApp, String cert, String signDigestAlg,String reason,String location) {
			super();
			this.signX1 = signX1;
			this.signY1 = signY1;
			this.signX2 = signX2;
			this.signY2 = signY2;
			this.signPage = signPage;
			this.signFieldName = signFieldName;
			this.signImg = signImg;
			this.certName = certName;
			this.certApp = certApp;
			this.cert = cert;
			this.signDigestAlg = signDigestAlg;
			this.reason = reason;
			this.location = location;
		}
		

		public int getSignX1() {
			return signX1;
		}

		public void setSignX1(int signX1) {
			this.signX1 = signX1;
		}

		public int getSignY1() {
			return signY1;
		}

		public void setSignY1(int signY1) {
			this.signY1 = signY1;
		}

		public int getSignX2() {
			return signX2;
		}

		public void setSignX2(int signX2) {
			this.signX2 = signX2;
		}

		public int getSignY2() {
			return signY2;
		}

		public void setSignY2(int signY2) {
			this.signY2 = signY2;
		}

		public int getSignPage() {
			return signPage;
		}

		public void setSignPage(int signPage) {
			this.signPage = signPage;
		}

		public String getSignFieldName() {
			return signFieldName;
		}

		public void setSignFieldName(String signFieldName) {
			this.signFieldName = signFieldName;
		}

		public Image getSignImg() {
			return signImg;
		}

		public void setSignImg(Image signImg) {
			this.signImg = signImg;
		}
		
		
		public String getCertName() {
			return certName;
		}

		public void setCertName(String certName) {
			this.certName = certName;
		}

		public String getCertApp() {
			return certApp;
		}

		public void setCertApp(String certApp) {
			this.certApp = certApp;
		}

		public String getCert() {
			return cert;
		}

		public void setCert(String cert) {
			this.cert = cert;
		}


		public String getSignDigestAlg() {
			return signDigestAlg;
		}

		public void setSignDigestAlg(String signDigestAlg) {
			this.signDigestAlg = signDigestAlg;
		}
		
		public String getReason() {
			return reason;
		}

		public void setReason(String reason) {
			this.reason = reason;
		}

		public String getLocation() {
			return location;
		}

		public void setLocation(String location) {
			this.location = location;
		}
	}
	
}
