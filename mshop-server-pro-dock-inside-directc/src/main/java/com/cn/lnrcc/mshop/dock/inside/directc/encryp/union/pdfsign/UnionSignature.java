package com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.pdfsign;

import java.security.GeneralSecurityException;

import com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.itextpdf.text.pdf.security.ExternalSignature;

public class UnionSignature implements ExternalSignature {
	private UnionPDFSignApi api;
	private String certName;
	private String certApp;
	private String hashAlgorithm;
	private String encryptionAlgorithm;
	public UnionSignature(UnionPDFSignApi api,String certName,String certApp,String encryptionAlgorithm,String hashAlgorithm, String provider)
	{
		this.api = api;
		this.certName = certName;
		this.certApp = certApp;
		if(encryptionAlgorithm == null) {
			if (hashAlgorithm == null || !hashAlgorithm.equals("SM3"))
				this.encryptionAlgorithm = "RSA";
			else
				this.encryptionAlgorithm = "SM2";
		}
		else
			this.encryptionAlgorithm = encryptionAlgorithm;
		
		if(hashAlgorithm == null)
			this.hashAlgorithm = "SHA1";
		else
			this.hashAlgorithm = hashAlgorithm;
	}
	

 
    public String getEncryptionAlgorithm() {
	    return encryptionAlgorithm;
    }

 
    public String getHashAlgorithm() {
	   return hashAlgorithm;
    }

 
    public byte[] sign(byte[] message) throws GeneralSecurityException 
    {
    	String signstr = null;
    	String hashID = null;
    	String data = new String(com.union.utils.Base64.getEncoder().encode(message));
    	if(hashAlgorithm.equalsIgnoreCase("SHA256") || hashAlgorithm.equalsIgnoreCase("SHA-256"))
    		hashID = "14";
    	else if (hashAlgorithm.equalsIgnoreCase("SM3"))
    		hashID = "13";
    	else
    		hashID = "01";
    	signstr = api.UnionSignatureForPDF(certName, certApp, hashID, null, "3", data);
    	if (signstr == null)
    		throw new GeneralSecurityException("sign error");

    	return com.union.utils.Base64.getDecoder().decode(signstr);
    }

}
