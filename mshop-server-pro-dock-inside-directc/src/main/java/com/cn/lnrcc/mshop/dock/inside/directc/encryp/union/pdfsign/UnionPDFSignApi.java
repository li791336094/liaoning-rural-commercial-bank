package com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.pdfsign;

import java.util.ArrayList;

import com.itextpdf.text.Image;
import com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.api.UnionCSSP;
import com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.api.UnionUAS;
import com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.custom.UnionCertInfo;
import com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.itextpdf.text.pdf.security.TSAClient;

import cfca.sadk.timestamp.client.api.TSClient;

public class UnionPDFSignApi {
	private static UnionCSSP cssp;
	private static UnionUAS uas;
	private static String transparentPictures = "iVBORw0KGgoAAAANSUhEUgAAALoAAABlCAYAAAD6ZvkLAAAA2ElEQVR42u3SMQ0AAAzDsPKHOwIrj8qHCUTJXwLrRMDoYHQwOhgdjA5GB6OD0TE6GB2MDkYHo4PRwehgdDA6Rgejg9HB6GB0MDoYHYwORsfoYHQwOhgdjA5GB6OD0cHoGB2MDkYHo4PRwehgdDA6GB2jg9HB6GB0MDoYHYwORgejY3QwOhgdjA5GB6OD0cHoYHSMDkYHo4PRwehgdDA6GB2MjtHB6GB0MDoYHYwORgejg9ExOhgdjA5GB6OD0cHoYHSMLgJGB6OD0cHoYHQwOhgdjI7RweiwoA2Lf5VSDX2tAAAAAElFTkSuQmCC";
	private PDFParameters  pdfParas = null;
	private ArrayList<PDFVerifyResult> pvrList = null;
	
	public UnionPDFSignApi(UnionCSSP api) {
		uas = null;
		cssp = api;
	}
	
	public UnionPDFSignApi(UnionUAS api) {
		cssp = null;
		uas = api;
	}
	
	public ArrayList<PDFVerifyResult> getPDFVerifyResults() {
		return pvrList;
	}

	public void addPDFVerifiyResult(PDFVerifyResult verifyret) {
		pvrList.add(verifyret);
	}

	public void initPDFParameters() {
		pdfParas = new PDFParameters();
	}

	public void setPdfFile(String srcPdfFile) {
		pdfParas.setSrcFile(srcPdfFile);
	}

	public void setSignPdfFile(String signPdfFile) {
		pdfParas.setSignPdfFile(signPdfFile);
	}

	public void setPdfOwnerPassword(String passwd) {
		if (passwd == null)
			return;
		pdfParas.setPasswd(passwd.getBytes());
	}
	
	public UnionCertInfo ParseCertificate(String b64Cert) {
		UnionCertInfo certinfo = new UnionCertInfo();
		if (cssp != null) {
			com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.api.UnionCSSP.Recv re = null;
			re = cssp.servEA85(b64Cert);
			if (re == null || re.getResponseCode() != 0)
				return null;
			certinfo.setSubject(re.getUserDN());
	    	certinfo.setSer_number(re.getSerialNum());
	    	certinfo.setIssuer_subject(re.getIssuserDN());
	    	certinfo.setStart_time(re.getStartTime());
	    	certinfo.setEnd_time(re.getEndTime());
	    	certinfo.setAlg_id(re.getAlgorithmID());
	    	certinfo.setPk(re.getPkValue());
	    	certinfo.setBase64Cert(b64Cert);
		} else if (uas != null) {
			com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.api.UnionUAS.Recv re = uas.servU01A(b64Cert);
			if (re == null || re.getResponseCode() != 0)
				return null;
	    	certinfo.setSubject(re.getUserDN());
	    	certinfo.setSer_number(re.getSerialNum());
	    	certinfo.setIssuer_subject(re.getIssuserDN());
	    	certinfo.setStart_time(re.getStartTime());
	    	certinfo.setEnd_time(re.getEndTime());
	    	certinfo.setAlg_id(re.getAlgorithmID());
	    	certinfo.setPk(re.getPkValue());
	    	certinfo.setBase64Cert(b64Cert);
		} else
			return null;
		return certinfo;
	}
	
	public boolean UnionVerifyForPDF(String mode, String certName, String certApp,
			String certData, String hashID, String userID, String dataType,
			String data, String sign) {
		boolean bret = false;
		if (cssp != null) {
			com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.api.UnionCSSP.Recv re = null;
			re = cssp.servEA81(mode, certName, certApp, certData, hashID, userID, dataType, data, sign);
			bret = (re != null && re.getResponseCode() == 0);
		}
		else if (uas != null) {
			com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.api.UnionUAS.Recv re = null;
			re = uas.servU018(mode, certName, certApp, certData, hashID, userID, dataType, data, sign,null);
			bret = (re != null && re.getResponseCode() == 0);
		}
		return bret;
	}
	
	public String UnionSignatureForPDF(String certName, String certApp, 
			String hashID, String userID, String dataType, String data) {
		String rst = null;
		if (cssp != null) {
			com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.api.UnionCSSP.Recv re = null;
			re = cssp.servEA80(certName, certApp, hashID, userID, dataType, data);
			if (re != null && re.getResponseCode() == 0)
				rst = re.getSign();
		} else if (uas != null) {
			com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.api.UnionUAS.Recv re = null;
			re = uas.servU017(certName, certApp, hashID, userID, dataType, data,null,null);
			if (re != null && re.getResponseCode() == 0)
				rst = new String(re.getSign());
		}

		return rst;
	}
	


	public int addPdfSignParameters(int x1, int y1, int pageNum, String fieldName, String stamp, String certName, String certApp,
			String hashID, String reason,String location) throws Exception {
		int x2 = x1 + 80;
		int y2 = y1 - 40 > 0 ? y1 - 40 : 0;
		String mode = "3";
		if (stamp == null) {
			stamp = transparentPictures;
			mode = "1";
		}
		return addPdfSignParameters(x1,y1,x2,y2,pageNum,fieldName,mode,stamp,certName,certApp,hashID,reason,location);
	}
	
	public int addPdfSignParameters(String fieldName, String certName, String certApp,
			String hashID, String reason,String location) throws Exception {
		return addPdfSignParameters(0,0,0,0,1,fieldName,"3",null,certName,certApp,hashID,reason,location);
	}
	
	private int addPdfSignParameters(int x1, int y1, int x2, int y2,
			int pageNum, String fieldName, String mode, String stamp,
			String certName, String certApp, String hashID,
			String reason,String location) throws Exception {
		String cert = null;
		if (cssp != null) {
			com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.api.UnionCSSP.Recv re = null;
			re = cssp.servEA82(certName, certApp);
			if (re != null && re.getResponseCode() == 0)
				cert = re.getCertData();
		}
		else if (uas != null) {
			com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.api.UnionUAS.Recv re = null;
			re = uas.servU019(certName, certApp);
			if (re != null && re.getResponseCode() == 0)
				cert = re.getCertData();
		}
		if (cert == null) {
			throw new Exception(
					"in addPdfSignParameters:: get certificate failed! errcode:"
							+ "-1");
		}
		return addRectangle2Sign(x1, y1, x2, y2, pageNum, fieldName, mode, stamp,
				certName, certApp, cert, hashID,reason,location);
	}
	
	private int addRectangle2Sign(int x1, int y1, int x2, int y2, int page,
			String fieldName, String mode, String stamp, String certName, String certApp,
			String cert, String hashID,String reason,String location) throws Exception {
		try {
			if (stamp == null || "".equals(stamp))
				pdfParas.addRectangleforSign(x1, y1, x2, y2, page, fieldName, null,
						certName, certApp, cert, hashID,reason,location);
			else {
				if (mode.equals("1")) {
					byte[] imgdata = null;
					imgdata = com.union.utils.Base64.getDecoder().decode(stamp);
					pdfParas.addRectangleforSign(x1, y1, x2, y2, page, fieldName,
							Image.getInstance(imgdata), certName, certApp, cert, hashID,reason,location);
				} else {
					pdfParas.addRectangleforSign(x1, y1, x2, y2, page, fieldName, Image.getInstance(stamp),
							certName, certApp, cert, hashID,reason,location);
				}
			}
			
		} catch (Exception e) {
			throw e;
		}
		return 0;
	}

	public int UnionPDFSign() {
		if (pdfParas == null) {
			return -1;
		}

		if (pdfParas.getPdfSignList().isEmpty()) {
			return -1;
		}
		int ret = 0;
		PDFSignature pdfSig = new PDFSignature(this);
		try {
			ret = pdfSig.Sign(pdfParas);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return -1;
		}
		return ret;
	}
	
	public int UnionPDFSign(TSClient tsClient) {
		if (pdfParas == null) {
			return -1;
		}

		if (pdfParas.getPdfSignList().isEmpty()) {
			return -1;
		}
		int ret = 0;
		PDFSignature pdfSig = new PDFSignature(this);
		try {
			ret = pdfSig.Sign(pdfParas, tsClient);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return -1;
		}
		return ret;
	}
	
	public int UnionPDFSign(boolean timeStamp) {
		if (pdfParas == null) {
			return -1;
		}

		if (pdfParas.getPdfSignList().isEmpty()) {
			return -1;
		}
		int ret = 0;
		PDFSignature pdfSig = new PDFSignature(this);
		try {
			ret = pdfSig.Sign(pdfParas, timeStamp);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return -1;
		}
		return ret;
	}

	public int UnionPDFSign(TSAClient tsaClient) {
		if (pdfParas == null) {
			return -1;
		}

		if (pdfParas.getPdfSignList().isEmpty()) {
			return -1;
		}
		int ret = 0;
		PDFSignature pdfSig = new PDFSignature(this);
		try {
			ret = pdfSig.Sign(pdfParas, tsaClient);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return -1;
		}
		return ret;
	}
	
	public int UnionPDFVerify(String signPdfFile) {
		return UnionPDFVerify(signPdfFile, null);
	}
	public int UnionPDFVerify(String signPdfFile, String filedName) {
		return UnionPDFVerify(signPdfFile, null, filedName);
	}
	public int UnionPDFVerify(String signPdfFile, byte[] passwd, String filedName) {
		PDFSignature pdfSig = new PDFSignature(this);
		pvrList = new ArrayList<PDFVerifyResult>();
		return pdfSig.UnionPDFVerify(signPdfFile, passwd, filedName);
	}
}
