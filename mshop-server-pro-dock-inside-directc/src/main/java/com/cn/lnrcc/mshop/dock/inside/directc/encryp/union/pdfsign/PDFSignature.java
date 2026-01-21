package com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.pdfsign;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Security;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import cfca.sadk.timestamp.client.api.TSClient;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.PdfSignatureAppearance;
import com.itextpdf.text.pdf.PdfSignatureAppearance.RenderingMode;
import com.itextpdf.text.pdf.PdfStamper;
import com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.itextpdf.text.pdf.security.BouncyCastleDigest;
import com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.itextpdf.text.pdf.security.ExternalDigest;
import com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.itextpdf.text.pdf.security.ExternalSignature;
import com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.itextpdf.text.pdf.security.MakeSignature;
import com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.itextpdf.text.pdf.security.MakeSignature.CryptoStandard;
import com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.itextpdf.text.pdf.security.PdfPKCS7;
import com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.itextpdf.text.pdf.security.TSAClient;
import com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.pdfsign.PDFParameters.PdfSignObject;
import com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.custom.UnionCertInfo;
 
public class PDFSignature {
	UnionPDFSignApi api = null;
	
	public PDFSignature( )
	{
	}
	
	public PDFSignature(UnionPDFSignApi api)
	{
		this.api = api;
	}
	
	public static X509Certificate loadCertificate(byte[] b)
	throws CertificateException {
		InputStream bis = new ByteArrayInputStream(b);
		X509Certificate certificate = null;
		CertificateFactory cf = getCertificateFactory();
		certificate = (X509Certificate) cf.generateCertificate(bis);
		try {
			bis.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
		return certificate;
	}

	public static CertificateFactory getCertificateFactory() {
		CertificateFactory cf = null;
		Provider provider = null;
 
		provider = new BouncyCastleProvider();
		Security.addProvider(provider);

		try {
			cf = CertificateFactory.getInstance("X.509", provider);
	 
		} catch (Exception e1) {
			e1.printStackTrace();
		}
		return cf;
	}
	
	
	public int Sign(PDFParameters para) throws Exception
	{
		/*
		Security.addProvider(new BouncyCastleProvider());
		PdfReader reader = para.initPdfReader();
		String file = para.getSignPdfFile();
		PdfStamper stamper = null;
		List<PdfSignObject> pdfSignList = para.getPdfSignList();
		InputStream inputStream = null;
		FileOutputStream outputStream = null;
		ByteArrayOutputStream result = new ByteArrayOutputStream();
		boolean firstFlag = true;
		try {
			for (PdfSignObject ps : pdfSignList) {
				// 多次签名，输入输出流交换
				ByteArrayOutputStream tempArrayOutputStream = new ByteArrayOutputStream();
				if (firstFlag == false)
					reader = new PdfReader(inputStream);
				else
					firstFlag = false;
				// 创建签章
				stamper = PdfStamper.createSignature(reader,
						tempArrayOutputStream, '\0', null, true);
				PdfSignatureAppearance appearance = stamper.getSignatureAppearance();
				appearance.setReason(ps.getReason());
				appearance.setLocation(ps.getLocation());
				
				Rectangle rectangle = null;
				if (ps.getSignImg() != null)
				{
					appearance.setSignatureGraphic(ps.getSignImg());
					appearance.setRenderingMode(RenderingMode.GRAPHIC);
				}
				rectangle = new Rectangle(ps.getSignX1(), ps.getSignY1(),ps.getSignX2(), ps.getSignY2());
				appearance.setVisibleSignature(rectangle, ps.getSignPage(),ps.getSignFieldName());
				
				String digestAlg = ps.getSignDigestAlg();
				X509Certificate cert = loadCertificate(com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.utils.Base64
						.getDecoder().decode(ps.getCert()));
				Certificate[] certificateChain = { cert };
				ExternalSignature es = null;
				ExternalDigest digest = null;
				es = new UnionSignature(api, ps.getCertName(), ps.getCertApp(),
						null, digestAlg, null);
				digest = new BouncyCastleDigest();
				MakeSignature.signDetached(appearance, digest, es,
						certificateChain, null, null, null, 0,
						CryptoStandard.CMS);
				stamper.close();
				reader.close();
				inputStream = new ByteArrayInputStream(
						tempArrayOutputStream.toByteArray());
				result = tempArrayOutputStream;
			}
            outputStream = new FileOutputStream(new File(file));
            outputStream.write(result.toByteArray());
            outputStream.flush();
		} catch (Exception e) {
			//e.printStackTrace();
			throw e;
		} finally {
			try {
				if (null != outputStream) {
					outputStream.close();
				}
				if (null != inputStream) {
					inputStream.close();
				}
				if (null != result) {
					result.close();
				}
			} catch (IOException e) {
				//e.printStackTrace();
				throw e;
			}
		}

		return 0;
		*/
		return Sign(para,null,null,false);
	}
	public int Sign(PDFParameters para, TSClient tsClient) throws Exception
	{
		return Sign(para,null,tsClient,false);
	}
	
	public int Sign(PDFParameters para,boolean timeStamp) throws Exception
	{
		return Sign(para,null,null,timeStamp);
	}
	
	public int Sign(PDFParameters para, TSAClient tsaClient, TSClient tsClient, boolean timeStamp) throws Exception
	{
		Security.addProvider(new BouncyCastleProvider());
		PdfReader reader = para.initPdfReader();
		String file = para.getSignPdfFile();
		PdfStamper stamper = null;
		List<PdfSignObject> pdfSignList = para.getPdfSignList();
		InputStream inputStream = null;
		FileOutputStream outputStream = null;
		ByteArrayOutputStream result = new ByteArrayOutputStream();
		boolean firstFlag = true;
		try {
			for (PdfSignObject ps : pdfSignList) {
				// 多次签名，输入输出流交换
				ByteArrayOutputStream tempArrayOutputStream = new ByteArrayOutputStream();
				if (firstFlag == false)
					reader = new PdfReader(inputStream);
				else
					firstFlag = false;
				// 创建签章
				stamper = PdfStamper.createSignature(reader,
						tempArrayOutputStream, '\0', null, true);
				PdfSignatureAppearance appearance = stamper.getSignatureAppearance();
				appearance.setReason(ps.getReason());
				appearance.setLocation(ps.getLocation());
				
				Rectangle rectangle = null;
				if (ps.getSignImg() != null)
				{
					appearance.setSignatureGraphic(ps.getSignImg());
					appearance.setRenderingMode(RenderingMode.GRAPHIC);
				}
				rectangle = new Rectangle(ps.getSignX1(), ps.getSignY1(),ps.getSignX2(), ps.getSignY2());
				appearance.setVisibleSignature(rectangle, ps.getSignPage(),ps.getSignFieldName());
				String digestAlg = ps.getSignDigestAlg();
				X509Certificate cert = loadCertificate(com.union.utils.Base64
						.getDecoder().decode(ps.getCert()));
				Certificate[] certificateChain = { cert };
				ExternalSignature es = null;
				ExternalDigest digest = null;
				es = new UnionSignature(api, ps.getCertName(), ps.getCertApp(),
						null, digestAlg, null);
				digest = new BouncyCastleDigest();
				MakeSignature.signDetached(appearance, digest, es,
						certificateChain, null, null, tsaClient, 0,
						CryptoStandard.CMS, tsClient,timeStamp);
				stamper.close();
				reader.close();
				inputStream = new ByteArrayInputStream(
						tempArrayOutputStream.toByteArray());
				result = tempArrayOutputStream;
			}
            outputStream = new FileOutputStream(new File(file));
            outputStream.write(result.toByteArray());
            outputStream.flush();
		} catch (Exception e) {
			//e.printStackTrace();
			throw e;
		} finally {
			try {
				if (null != outputStream) {
					outputStream.close();
				}
				if (null != inputStream) {
					inputStream.close();
				}
				if (null != result) {
					result.close();
				}
			} catch (IOException e) {
				//e.printStackTrace();
				throw e;
			}
		}

		return 0;
	}
	
	public int Sign(PDFParameters para, TSAClient tsaClient) throws Exception
	{
		return Sign(para,tsaClient,null,false);
	}
	
	public int UnionPDFVerify(String srcFile,byte[] passwd){
		return UnionPDFVerify(srcFile, passwd, null);
	}
	
	public int UnionPDFVerify(String srcFile,byte[] passwd, String filedName)
	{
		   int ret = 0;
		   PdfReader reader = null;
		   try {
			if(passwd ==null)
				reader = new PdfReader(srcFile);
			else
				reader = new PdfReader(srcFile,passwd);
		   }
		   catch (Exception e) {
			   ret = -15;
			   return ret;
		   }
		   Security.addProvider(new BouncyCastleProvider());
		   UnionAcroFieldsSign af = new UnionAcroFieldsSign(reader);
		   int num = 0;
		   boolean isFoundFiled = false;
		   int totalRevisions = af.getTotalRevisions();
	       ArrayList<String> names = af.getSignatureNames();
	       for (String name : names) {
	    	    if (filedName != null && !name.equals(filedName)) {
	    	    	num++;
	    	    	continue;
	    	    }
	    	    isFoundFiled = true;
	            PdfPKCS7 pk = af.verifySignature(name);
	            UnionCertInfo certinfo = null;
	            PDFVerifyResult pvr = new PDFVerifyResult();
	            pvr.setFieldName(name);
	            try {
	            	X509Certificate cert = pk.getSigningCertificate();
	            	String base64Cert = new String(com.union.utils.Base64.getEncoder().encode(cert.getEncoded()));
	            	certinfo = api.ParseCertificate(base64Cert);
	            	if (certinfo == null) {
	            		ret = -1;
	            		pvr.setReturnCode(ret);
	    				pvr.setErrorMessage("Decode Certificate failed!");
	    				api.addPDFVerifiyResult(pvr);
	    				return ret;
	            	}
	            	pvr.setCertInfo(certinfo);
					if(!pk.verify(this.api)) {
	            		ret = -19;
	            		pvr.setReturnCode(ret);
	    				pvr.setErrorMessage("verify failed!");
	    				api.addPDFVerifiyResult(pvr);
	    				return ret;
					}
					else {
						pvr.setReturnCode(0);
	    				pvr.setErrorMessage("");
	    				api.addPDFVerifiyResult(pvr);
	    				num++;
	    				continue;
					}
				} catch (GeneralSecurityException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
					ret = -1;
					pvr.setReturnCode(ret);
    				pvr.setErrorMessage("pdfsignature verify fail! " + e.getMessage());
    				api.addPDFVerifiyResult(pvr);
    				num++;
    				continue;
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
					ret = -1;
					pvr.setReturnCode(ret);
    				pvr.setErrorMessage("pdfsignature verify fail2! " + e.getMessage());
    				api.addPDFVerifiyResult(pvr);
    				num++;
    				continue;
				}
	        }
	       reader.close();

	       if (filedName != null && isFoundFiled == false)
	    	   return -2;
	       
	       if (totalRevisions > num || num == 0)
	    	   ret = -3;
		   return ret;
	}

}
