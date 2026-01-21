package com.cn.lnrcc.mshop.dock.inside.directc.encryp.entity;

import javax.xml.soap.Detail;

/**
 * xml锟斤拷body锟叫碉拷锟街讹拷;锟斤拷锟斤拷锟斤拷锟斤拷锟斤拷锟斤拷锟�
 * 
 * @author Administrator
 * 
 */
public class body {
	private String SM2KeyName;
	private String mode;
	private String ascFlag;
	private String lenOfMsgHead;
	private String keyName;
	private String algorithmID;
	private String fillMode;
	private String data;
	private String plainPin;
	private String pinBlock;
	private String accNo;
	private String format;
	private String hsmIP;
	private String hsmCmdReq;
	private String hsmCmdRes;
	private String keyGroup;
	private String keyType;
	private String keyLen;
	private String updateKeyFlag;
	private String oldVersionKeyIsUsed;
	private String inputFlag;
	private String outputFlag;
	private String effectiveDays;
	private String enabled;
	private String activeDate;
	private String keyApplyPlatform;
	private String keyDistributePlatform;
	private String exportFlag;
	private String exportLmkKey;
	private String protectKey;
	private String keyValue3;
	

	private String keyValue2;
	private String keyValue;
	private String protectFlag;
	private String numOfComponent;
	private String formatName;
	private String appendPrintNum;
	private String status; // 1A 状态
	private String creatorType; // 10A 锟斤拷锟斤拷锟斤拷锟斤拷锟斤拷
	private String creator; // 40A 锟斤拷锟斤拷锟斤拷
	private String createTime; // 14A 锟斤拷锟斤拷时锟斤拷
	private String keyUpdateTime; // 14A 锟斤拷钥锟斤拷锟斤拷时锟斤拷
	private String usingUnit; // 16A 使锟矫碉拷位
	private String remark; // 128A 锟斤拷注
	private String pkExponent;
	private String vkStoreLocation;
	private String vkIndex;
	private String pkValue;
	private String vkValue;
	private String organizationName;
	private String pinSoftEncrypt;
	private String oriName;
	

	private String dstName;

	private String pinLen;
	private String pinOffset;
	private String keyNameOfZPK;
	private String minPinLen;
	private String checkFlag;
	private String checkData;
	private String checkPINByZpk;
	private String pinFormat;
	private String ruleOfPIN;
	private String resultOfCheck;
	private String checkData1;
	private String checkData2;
	private String decimalFlag;
	private String decimalTable;
	private String expirationDate;
	private String serviceCode;
	private String PVV;
	private String CVV;
	private String keyName1;
	private String keyName2;
	private String accNo1;
	private String accNo2;
	private String format1;
	private String format2;

	private String keyNameOfPVK;
	private String pinBlockByLMK;
	private String checkFlag1;
	private String checkFlag2;
	private String referenceNumber;
	private String clearPin;
	private String dataType;
	private String mac;
	private String keyValue1;
	private String iv;
	private String dataLen;
	private String dataFillMode;
	private String hashID;
	private String userID;

	private String sign;
	private String plainData;
	private String cipherDataLen;
	private String cipherData;
	private String pkKeyName;
	private String zpkKeyName;
	private String pinByPK;
	private String pinByZpk;
	private String pinByZPK;
	private String pinByZPK2;
	private String idLen;
	private String id;
	private String uniqueID;
	private String version;
	private String pan;
	private String atc;
	private String arqcData;
	private String arqc;
	private String iccType;
	private String arc;
	private String verifyArqc;
	private String arpc;
	private String ciperData;

	private String pfxFileName;
	private String pix;
	private String passwd;
	private String certVersion;
	private String bankID;
	private String p7bFileName;
	private String certID;
	private String pkcs7Env;

	private String iv_mac;
	private String macFillData;
	private String encFillData;
	private String scheme;
	private String rootKeyName;
	private String rootDiscreteData;
	private String pkType;
	private String protectKeyName;
	private String pkDiscreteData;
	private String sessionFlag;
	private String sessionFactor;
	private String iv_cbc;
	private String encFillOffset;
	private String macFillOffset;
	private String rootDiscreteNum;
	private String pkDiscreteNum;

	private String keyIndex;
	private String keyDiscreteData;
	private String keyDiscreteNum;
	private String GC_Data;
	private String encryptFlag;
	private String encryptAlgorithmID;
	private String macFlag;
	private String macAlgorithmID;

	private String inScheme;
	private String inGC_Data;
	private String inKeyFlag;
	private String inKeyIndex;
	private String inKeyName;
	private String inDiscreteNum;
	private String inDiscreteData;
	private String outScheme;
	private String outGC_Data;
	private String outKeyFlag;
	private String outKeyIndex;
	private String outKeyName;
	private String outDiscreteNum;
	private String outDiscreteData;
	private String oriAccNo;
	private String desAccNo;
	private String dstAccNo;


	private String oriPIN;
	private String desPIN;
	private String oriPINBlock;
	private String PinOfSM3;

	private String termType;
	private String termID;
	private String authCode;
	private String keyPlatformID;
	private String pk;
	private String vk;
	private String authCodeLen;
	private String authCodeType;
	private String discreteNum;
	private String discreteData;
	private String sessionData;
	private String verify;
	private String desPINBlock;
	private String desPinBlock;
	private String rsaName;
	private String edkName;
	private String zpkName;
	private String desName;
	private String pvkName;
	private String pinType;
	private String flag;
	private String pinByMD5;
	private String digest;
	private String keyID;
	private String kekName;
	private String masterKey;
	private String divData;
	private String keyByPk;
	private String CFYJ;
	private String pinFactor;
	private String sha1;
	private String uniqueIDLen;
	private String pin;
	private String softPin;
	private String oriKeyName;
	private String desKeyName;
	private String oriFormat;
	private String desFormat;
	private String changeFlag;
	
	private String orgData;
	private String appName;
	private String algFlag;
	private String signFlag;
	private String certData;
	private String certExportFlag;
	private String certExist;
	private String tag;
	private String verifyFlag;
	private String CRLFlag;
	private String keyByPK;
	private String keyByLmk;
	private String random;
	private String pinSpec;
	
	private String caName;
	private String sendFlag;
	private String pkcs7Str;
	
	private String zmkName;
	private String kekByPk;
	private String zmkByKek;
	private String zmkCheckValue;
	
	/*-----START add by zhouxw 16.02.25()-----*/
	private String saltedOffset;
	private String saltedData;
	private String plainCode;
	private String encryptCode;
	/*-----END add by zhouxw 16.02.25-----*/
	
	// add by leipp 20160304
	private String pkName;
	private String edkKeyName;
	private String dataFlag;
	private String logId;
	private String pinByEdk;
	// add by leipp end 20160304
	
	private String checkPin;
	
	public String getPinByEdk() {
		return pinByEdk;
	}

	public void setPinByEdk(String pinByEdk) {
		this.pinByEdk = pinByEdk;
	}
	
	public String getCheckPin() {
		return checkPin;
	}

	public void setCheckPin(String checkPin) {
		this.checkPin = checkPin;
	}

	public String getLenOfPIN() {
		return lenOfPIN;
	}

	public void setLenOfPIN(String lenOfPIN) {
		this.lenOfPIN = lenOfPIN;
	}

	private String lenOfPIN;
	
	
	public String getLogId() {
		return logId;
	}

	public void setLogId(String logId) {
		this.logId = logId;
	}

	public String getDataFlag() {
		return dataFlag;
	}

	public void setDataFlag(String dataFlag) {
		this.dataFlag = dataFlag;
	}

	public String getEdkKeyName() {
		return edkKeyName;
	}

	public void setEdkKeyName(String edkKeyName) {
		this.edkKeyName = edkKeyName;
	}

	public String getPkName() {
		return pkName;
	}

	public void setPkName(String pkName) {
		this.pkName = pkName;
	}

	public String getSaltedOffset(){
		return saltedOffset;
	}
	
	public void setSaltedOffset(String saltedOffset){
		this.saltedOffset = saltedOffset;
	}
	
	public String getSaltedData(){
		return saltedData;
	}
	
	public void setSaltedData(String saltedData){
		this.saltedData = saltedData;
	}
	
	public String getPlainCode(){
		return plainCode;
	}
	
	public void setPlainCode(String plainCode){
		this.plainCode = plainCode;
	}
	
	public String getEncryptCode(){
		return encryptCode;
	}
	
	public void setEncryptCode(String encryptCode){
		this.encryptCode = encryptCode;
	}
	
	public String getZmkByKek() {
		return zmkByKek;
	}

	public void setZmkByKek(String zmkByKek) {
		this.zmkByKek = zmkByKek;
	}
	
	public String getZmkCheckValue() {
		return zmkCheckValue;
	}

	public void setZmkCheckValue(String zmkCheckValue) {
		this.zmkCheckValue = zmkCheckValue;
	}

	public String getZmkName() {
		return zmkName;
	}

	public void setZmkName(String zmkName) {
		this.zmkName = zmkName;
	}
	public String getKekByPk() {
		return kekByPk;
	}

	public void setKekByPk(String kekByPk) {
		this.kekByPk = kekByPk;
	}
	
	public String getCaName() {
		return caName;
	}

	public void setCaName(String caFileName) {
		this.caName = caFileName;
	}
			
	public String getSendFlag(){
		return sendFlag;
	}
			
	public void setSendFlag(String SendFlag){
		this.sendFlag = SendFlag;
	}
			
	public String getPkcs7Str(){
		return pkcs7Str;
	}
			
	public void setPkcs7Str(String Pkcs7Str){
		this.pkcs7Str = Pkcs7Str;
	}
	
	public String getPinSpec() {
		return pinSpec;
	}

	public void setPinSpec(String pinSpec) {
		this.pinSpec = pinSpec;
	}

	public String getRandom() {
		return random;
	}

	public void setRandom(String random) {
		this.random = random;
	}

	public String getKeyByPK() {
		return keyByPK;
	}

	public void setKeyByLmk(String keyByLmk) {
		this.keyByLmk = keyByLmk;
	}
	
	public String getKeyByLmk() {
		return keyByLmk;
	}

	public void setKeyByPK(String keyByPK) {
		this.keyByPK = keyByPK;
	}

	public String getCRLFlag() {
		return CRLFlag;
	}

	public void setCRLFlag(String cRLFlag) {
		CRLFlag = cRLFlag;
	}

	public String getVerifyFlag() {
		return verifyFlag;
	}

	public void setVerifyFlag(String verifyFlag) {
		this.verifyFlag = verifyFlag;
	}

	public String getTag() {
		return tag;
	}

	public void setTag(String tag) {
		this.tag = tag;
	}

	public String getCertExist() {
		return certExist;
	}

	public void setCertExist(String certExist) {
		this.certExist = certExist;
	}

	public String getCertExportFlag() {
		return certExportFlag;
	}

	public void setCertExportFlag(String certExportFlag) {
		this.certExportFlag = certExportFlag;
	}
	
	public String getCertData() {
		return certData;
	}

	public void setCertData(String certData) {
		this.certData = certData;
	}

	public String getOrgData() {
		return orgData;
	}

	public void setOrgData(String orgData) {
		this.orgData = orgData;
	}

	public String getAppName() {
		return appName;
	}

	public void setAppName(String appName) {
		this.appName = appName;
	}

	public String getAlgFlag() {
		return algFlag;
	}

	public void setAlgFlag(String algFlag) {
		this.algFlag = algFlag;
	}

	public String getSignFlag() {
		return signFlag;
	}

	public void setSignFlag(String signFlag) {
		this.signFlag = signFlag;
	}

	//pbocKms
	private String icStandard;
	private String cardBin;
	private String lengthOfRSA;
	private String EF04;
	private String EF06;
	private String EF08;
	private String EF10;
	private String recordNo;
	private String iccPAN;
	private String iccAppNum;
	private String ICCExpires01;
	private String signData01;
	private String dataVerificationCode01;
	private String ICCExpires02;
	private String signData02;
	private String dataVerificationCode02;
	private String ICCExpires03;
	private String signData03;
	private String dataVerificationCode03;
	private String appExtension;
	private String securityFileData;
	private String length;
	private String protectKeyVersion;
	private String signData;
	private String icExpires;
	private String dataVerificationCode;
	private String icDerPK;
	private String rootKeyVersion;
	private String keyFormat;
	private String algorithmMode;
	private String IV;
	private String dst_IV;
	private String srcKeyName;
	private String srcKeyVersion;
	private String srcMode;
	private String dstKeyName;
	private String dstKeyVersion;
	private String dstMode;
	private String srcCiphertext;
	private String encMode;
	private String certName;
	private String certValue;
	private String derPK;
	private String compM;
	private String compD;
	private String compP;
	private String compQ;
	private String compDMP1;
	private String compDMQ1;
	private String compCOEF;
	private String vkBykek;
	private String lastICPK;
	private String signStaticData;
	private String signCertData;
	private String checkValue;
	private String dstCiphertext;
	private String alarmDay;
	private String fieldName;
	private String serviceVersion;
    private byte[] asxCiperData;
    private byte[] asxPlainData;
    private String keyNameOfZpk;
    private String keyNameOfPvk;	

	//IKMS
	private String protectKeyIndex;
	private String protectDiscreteNum;
	private String protectDiscreteData;
	private String keyPrefix;
	private String keySuffix;
	private String apduCmdHead;
	private String encData;
	private String decData;
	private String srcKeyIndex;
	private String srcKeyType;
	private String dstKeyIndex;
	private String dstKeyType;
	private String protectKeyType;

	private String component1;
	private String component2;
	private String component3;
	private String component4;
	private String component5;
	private String component6;
	private String component7;
	private String component8;
	private String component9;

	//TKMS
	private String hsmGroupID;
	private String keyVersion;
	private String maxEffectiveDays;
	private String totalNum;
	private Detail detail;
	private String ip;
	private String serialNo;
	private String validDays;
	private String note1;
	private String note2;
	private String cert;
	
	//dpssAPI
	private String reqTime;
	
	/*-----START add by longwx 15.06.02(KMS3锟斤拷全锟斤拷锟斤拷涌锟�)-----*/
	private String encryptFillData;
	private String encryptFillOffset;
	private String ivMac;
	private String macData;
	private String macOffset;
	private String criperData;
	/*-----END add by longwx 15.06.02(KMS3锟斤拷全锟斤拷锟斤拷涌锟�)-----*/
	
	/*-----START add by longwx 15.06.03(锟斤拷锟斤拷农锟斤拷锟斤拷)-----*/
	private String zekKeyName1;
	private String zekKeyName2;
	/*-----END add by longwx 15.06.03(锟斤拷锟斤拷农锟斤拷锟斤拷)-----*/
	
	/*-----START add by longwx 15.06.09(KMS3锟斤拷全锟斤拷锟斤拷涌锟�)-----*/
	private String mkDvsData;
	private String pkDvsData;
	/*-----END add by longwx 15.06.09(KMS3锟斤拷全锟斤拷锟斤拷涌锟�)-----*/
	
	/*-----START add by wangww 15.11.09(KMS3锟斤拷全锟斤拷锟斤拷涌锟終018)-----*/
	private String appHandle;
	private String keyCheckValue;
	
	private String kmuName;
	private String kmuKeyVersion;
	private String tkName;
	private String tkKeyVersion;
	private String disperFactor;
	/*-----END add by wangww 15.11.09(KMS3锟斤拷全锟斤拷锟斤拷涌锟終018)-----*/
	
	/*-----START add by wangww 15.12.17(农锟斤拷)-----*/
	private String fullKeyName1;
	private String fullKeyName2;
	private String fullKeyName;
	private String lenOfMacData;
	
	private String keyByZmk;
	private String zekName;
	private String encFlag;
	private String pinByLmk;
	/*-----END add by wangww 15.12.17-----*/
	/*-----START add by wangww 15.12.18()-----*/
	private String accout;
	private String resPinFormat;
	private String parameter;
	private String resPinBlock;
	private String psn;
	private String IndexofAP;
	private String zmkKeyName;
	private String dataBuf;
	/*-----END add by wangww 15.12.17-----*/
	
	public String getAppHandle() {
		return appHandle;
	}

	public void setAppHandle(String appHandle) {
		this.appHandle = appHandle;
	}
	public String getKeyCheckValue() {
		return keyCheckValue;
	}

	public void setKeyCheckValue(String keyCheckValue) {
		this.keyCheckValue = keyCheckValue;
	}
	
	public String getKmuName() {
		return kmuName;
	}

	public void setKmuName(String kmuName) {
		this.kmuName = kmuName;
	}
	
	public String getKmuKeyVersion() {
		return kmuKeyVersion;
	}

	public void setKmuKeyVersion(String kmuKeyVersion) {
		this.kmuKeyVersion = kmuKeyVersion;
	}
	
	public String getTkName() {
		return tkName;
	}

	public void setTkName(String tkName) {
		this.tkName = tkName;
	}
	
	public String getTkKeyVersion() {
		return tkKeyVersion;
	}

	public void setTkKeyVersion(String tkKeyVersion) {
		this.tkKeyVersion = tkKeyVersion;
	}
	
	public String getDisperFactor() {
		return disperFactor;
	}

	public void setDisperFactor(String disperFactor) {
		this.disperFactor = disperFactor;
	}
	
	
	
	
	
	private String randData;
	private String zpk1ByPk;
	private String vkName;
	private String zpk2Name;
	private String pinBlock1;
	private String srcAccNo;
	private String pinMode;
		
	// OPT
	private String tokenID;
	private String activeCode;
	private String otp;
	private String QCodeLen;
	private String QCode;
	private String info;
	private String lockCode;
	private String resetCode;
	private String otp1;
	private String otp2;
	private String windowsType;
	private String reason;
	private String CheckValue;
	private String challengeCode;
	private String sequenceNum;
	private String lenOfDot;
	private String matrixColumnNum;
	private String matrixRowNum;
	private String site;
	private String applyTime;
	private String hash;

	
	public String getApplyTime() {
		return applyTime;
	}

	public void setApplyTime(String applyTime) {
		this.applyTime = applyTime;
	}

	public String getHash() {
		return hash;
	}

	public void setHash(String hash) {
		this.hash = hash;
	}

	public String getSite() {
		return site;
	}

	public void setSite(String site) {
		this.site = site;
	}

	public String getChallengeCode() {
		return challengeCode;
	}

	public void setChallengeCode(String challengeCode) {
		this.challengeCode = challengeCode;
	}

	public String getSequenceNum() {
		return sequenceNum;
	}

	public void setSequenceNum(String sequenceNum) {
		this.sequenceNum = sequenceNum;
	}

	public String getLenOfDot() {
		return lenOfDot;
	}

	public void setLenOfDot(String lenOfDot) {
		this.lenOfDot = lenOfDot;
	}

	public String getMatrixColumnNum() {
		return matrixColumnNum;
	}

	public void setMatrixColumnNum(String matrixColumnNum) {
		this.matrixColumnNum = matrixColumnNum;
	}

	public String getMatrixRowNum() {
		return matrixRowNum;
	}

	public void setMatrixRowNum(String matrixRowNum) {
		this.matrixRowNum = matrixRowNum;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public String getOtp1() {
		return otp1;
	}

	public void setOtp1(String otp1) {
		this.otp1 = otp1;
	}

	public String getOtp2() {
		return otp2;
	}

	public void setOtp2(String otp2) {
		this.otp2 = otp2;
	}

	public String getWindowsType() {
		return windowsType;
	}

	public void setWindowsType(String windowsType) {
		this.windowsType = windowsType;
	}

	public String getResetCode() {
		return resetCode;
	}

	public void setResetCode(String resetCode) {
		this.resetCode = resetCode;
	}

	public String getLockCode() {
		return lockCode;
	}

	public void setLockCode(String lockCode) {
		this.lockCode = lockCode;
	}

	public String getInfo() {
		return info;
	}

	public void setInfo(String info) {
		this.info = info;
	}

	public String getQCode() {
		return QCode;
	}

	public void setQCode(String qCode) {
		QCode = qCode;
	}
	
	public String getQCodeLen() {
		return QCodeLen;
	}

	public void setQCodeLen(String qCodeLen) {
		QCodeLen = qCodeLen;
	}
	
	public String getOtp() {
		return otp;
	}

	public void setOtp(String otp) {
		this.otp = otp;
	}
	
	public String getActiveCode() {
		return activeCode;
	}

	public void setActiveCode(String activeCode) {
		this.activeCode = activeCode;
	}
	
	public String getTokenID() {
		return tokenID;
	}

	public void setTokenID(String tokenID) {
		this.tokenID = tokenID;
	}	

	public String getPinMode() {
		return pinMode;
	}

	public void setPinMode(String pinMode) {
		this.pinMode = pinMode;
	}

	public String getSoftPin() {
		return softPin;
	}

	public void setSoftPin(String softPin) {
		this.softPin = softPin;
	}

	public String getPin() {
		return pin;
	}

	public void setPin(String pin) {
		this.pin = pin;
	}

	public String getKeyNameOfPvk() {
		return keyNameOfPvk;
	}

	public void setKeyNameOfPvk(String keyNameOfPvk) {
		this.keyNameOfPvk = keyNameOfPvk;
	}

	public String getKeyNameOfZpk() {
		return keyNameOfZpk;
	}

	public void setKeyNameOfZpk(String keyNameOfZpk) {
		this.keyNameOfZpk = keyNameOfZpk;
	}

	public String getReqTime() {
		return reqTime;
	}

	public void setReqTime(String reqTime) {
		this.reqTime = reqTime;
	}

	public byte[] getAsxPlainData() {
		return asxPlainData;
	}

	public void setAsxPlainData(byte[] asxPlainData) {
		this.asxPlainData = asxPlainData;
	}

	public byte[] getAsxCiperData() {
		return asxCiperData;
	}

	public void setAsxCiperData(byte[] asxCiperData) {
		this.asxCiperData = asxCiperData;
	}

	public String getServiceVersion() {
		return serviceVersion;
	}

	public void setServiceVersion(String serviceVersion) {
		this.serviceVersion = serviceVersion;
	}
	public String getIp() {
		return ip;
	}

	public void setIp(String ip) {
		this.ip = ip;
	}


	public String getSerialNo() {
		return serialNo;
	}

	public void setSerialNo(String serialNo) {
		this.serialNo = serialNo;
	}

	public String getValidDays() {
		return validDays;
	}

	public void setValidDays(String validDays) {
		this.validDays = validDays;
	}

	public String getNote1() {
		return note1;
	}

	public void setNote1(String note1) {
		this.note1 = note1;
	}

	public String getNote2() {
		return note2;
	}

	public void setNote2(String note2) {
		this.note2 = note2;
	}

	public String getCert() {
		return cert;
	}

	public void setCert(String cert) {
		this.cert = cert;
	}

	public String getProtectKeyType() {
		return protectKeyType;
	}

	public void setProtectKeyType(String protectKeyType) {
		this.protectKeyType = protectKeyType;
	}

	public String getSrcKeyIndex() {
		return srcKeyIndex;
	}

	public void setSrcKeyIndex(String srcKeyIndex) {
		this.srcKeyIndex = srcKeyIndex;
	}

	public String getSrcKeyType() {
		return srcKeyType;
	}

	public void setSrcKeyType(String srcKeyType) {
		this.srcKeyType = srcKeyType;
	}

	public String getDstKeyIndex() {
		return dstKeyIndex;
	}

	public void setDstKeyIndex(String dstKeyIndex) {
		this.dstKeyIndex = dstKeyIndex;
	}

	public String getDstKeyType() {
		return dstKeyType;
	}

	public void setDstKeyType(String dstKeyType) {
		this.dstKeyType = dstKeyType;
	}

	public Detail getDetail() {
		return detail;
	}

	public void setDetail(Detail detail) {
		this.detail = detail;
	}

	
	
	public String getAlarmDay() {
		return alarmDay;
	}

	public void setAlarmDay(String alarmDay) {
		this.alarmDay = alarmDay;
	}

	public String getFieldName() {
		return fieldName;
	}

	public void setFieldName(String fieldName) {
		this.fieldName = fieldName;
	}

	public String getTotalNum() {
		return totalNum;
	}

	public void setTotalNum(String totalNum) {
		this.totalNum = totalNum;
	}

	public String getMaxEffectiveDays() {
		return maxEffectiveDays;
	}

	public void setMaxEffectiveDays(String maxEffectiveDays) {
		this.maxEffectiveDays = maxEffectiveDays;
	}

	public String getKeyVersion() {
		return keyVersion;
	}

	public void setKeyVersion(String keyVersion) {
		this.keyVersion = keyVersion;
	}

	public String getHsmGroupID() {
		return hsmGroupID;
	}

	public void setHsmGroupID(String hsmGroupID) {
		this.hsmGroupID = hsmGroupID;
	}

	public String getPinByMD5() {
		return pinByMD5;
	}

	public void setPinByMD5(String pinByMD5) {
		this.pinByMD5 = pinByMD5;
	}

	public String getPinType() {
		return pinType;
	}

	public void setPinType(String pinType) {
		this.pinType = pinType;
	}

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	public String getRsaName() {
		return rsaName;
	}

	public void setRsaName(String rsaName) {
		this.rsaName = rsaName;
	}
	
	public String getDesName() {
		return desName;
	}

	public void setDesName(String desName) {
		this.desName = desName;
	}

	public String getEdkName() {
		return edkName;
	}

	public void setEdkName(String edkName) {
		this.edkName = edkName;
	}

	public String getZpkName() {
		return zpkName;
	}

	public void setZpkName(String zpkName) {
		this.zpkName = zpkName;
	}
	
	public String getPvkName() {
		return pvkName;
	}

	public void setPvkName(String pvkName) {
		this.pvkName = pvkName;
	}

	public String getDecData() {
		return decData;
	}

	public void setDecData(String decData) {
		this.decData = decData;
	}

	public String getEncData() {
		return encData;
	}

	public void setEncData(String encData) {
		this.encData = encData;
	}

	public String getProtectKeyIndex() {
		return protectKeyIndex;
	}

	public void setProtectKeyIndex(String protectKeyIndex) {
		this.protectKeyIndex = protectKeyIndex;
	}

	public String getProtectDiscreteNum() {
		return protectDiscreteNum;
	}

	public void setProtectDiscreteNum(String protectDiscreteNum) {
		this.protectDiscreteNum = protectDiscreteNum;
	}

	public String getProtectDiscreteData() {
		return protectDiscreteData;
	}

	public void setProtectDiscreteData(String protectDiscreteData) {
		this.protectDiscreteData = protectDiscreteData;
	}

	public String getKeyPrefix() {
		return keyPrefix;
	}

	public void setKeyPrefix(String keyPrefix) {
		this.keyPrefix = keyPrefix;
	}

	public String getKeySuffix() {
		return keySuffix;
	}

	public void setKeySuffix(String keySuffix) {
		this.keySuffix = keySuffix;
	}

	public String getApduCmdHead() {
		return apduCmdHead;
	}

	public void setApduCmdHead(String apduCmdHead) {
		this.apduCmdHead = apduCmdHead;
	}

	public String getDesPINBlock() {
		return desPINBlock;
	}

	public void setDesPINBlock(String desPINBlock) {
		this.desPINBlock = desPINBlock;
	}

	public String getVerify() {
		return verify;
	}

	public void setVerify(String verify) {
		this.verify = verify;
	}

	public String getIcStandard() {
		return icStandard;
	}

	public void setIcStandard(String icStandard) {
		this.icStandard = icStandard;
	}

	public String getCardBin() {
		return cardBin;
	}

	public void setCardBin(String cardBin) {
		this.cardBin = cardBin;
	}

	public String getLengthOfRSA() {
		return lengthOfRSA;
	}

	public void setLengthOfRSA(String lengthOfRSA) {
		this.lengthOfRSA = lengthOfRSA;
	}

	public String getEF04() {
		return EF04;
	}

	public void setEF04(String eF04) {
		EF04 = eF04;
	}

	public String getEF06() {
		return EF06;
	}

	public void setEF06(String eF06) {
		EF06 = eF06;
	}

	public String getEF08() {
		return EF08;
	}

	public void setEF08(String eF08) {
		EF08 = eF08;
	}

	public String getEF10() {
		return EF10;
	}

	public void setEF10(String eF10) {
		EF10 = eF10;
	}

	public String getRecordNo() {
		return recordNo;
	}

	public void setRecordNo(String recordNo) {
		this.recordNo = recordNo;
	}

	public String getIccPAN() {
		return iccPAN;
	}

	public void setIccPAN(String iccPAN) {
		this.iccPAN = iccPAN;
	}

	public String getIccAppNum() {
		return iccAppNum;
	}

	public void setIccAppNum(String iccAppNum) {
		this.iccAppNum = iccAppNum;
	}

	public String getICCExpires01() {
		return ICCExpires01;
	}

	public void setICCExpires01(String iCCExpires01) {
		ICCExpires01 = iCCExpires01;
	}

	public String getSignData01() {
		return signData01;
	}

	public void setSignData01(String signData01) {
		this.signData01 = signData01;
	}

	public String getDataVerificationCode01() {
		return dataVerificationCode01;
	}

	public void setDataVerificationCode01(String dataVerificationCode01) {
		this.dataVerificationCode01 = dataVerificationCode01;
	}

	public String getICCExpires02() {
		return ICCExpires02;
	}

	public void setICCExpires02(String iCCExpires02) {
		ICCExpires02 = iCCExpires02;
	}

	public String getSignData02() {
		return signData02;
	}

	public void setSignData02(String signData02) {
		this.signData02 = signData02;
	}

	public String getDataVerificationCode02() {
		return dataVerificationCode02;
	}

	public void setDataVerificationCode02(String dataVerificationCode02) {
		this.dataVerificationCode02 = dataVerificationCode02;
	}

	public String getICCExpires03() {
		return ICCExpires03;
	}

	public void setICCExpires03(String iCCExpires03) {
		ICCExpires03 = iCCExpires03;
	}

	public String getSignData03() {
		return signData03;
	}

	public void setSignData03(String signData03) {
		this.signData03 = signData03;
	}

	public String getDataVerificationCode03() {
		return dataVerificationCode03;
	}

	public void setDataVerificationCode03(String dataVerificationCode03) {
		this.dataVerificationCode03 = dataVerificationCode03;
	}

	public String getAppExtension() {
		return appExtension;
	}

	public void setAppExtension(String appExtension) {
		this.appExtension = appExtension;
	}

	public String getSecurityFileData() {
		return securityFileData;
	}

	public void setSecurityFileData(String securityFileData) {
		this.securityFileData = securityFileData;
	}

	public String getLength() {
		return length;
	}

	public void setLength(String length) {
		this.length = length;
	}

	public String getProtectKeyVersion() {
		return protectKeyVersion;
	}

	public void setProtectKeyVersion(String protectKeyVersion) {
		this.protectKeyVersion = protectKeyVersion;
	}

	public String getSignData() {
		return signData;
	}

	public void setSignData(String signData) {
		this.signData = signData;
	}

	public String getIcExpires() {
		return icExpires;
	}

	public void setIcExpires(String icExpires) {
		this.icExpires = icExpires;
	}

	public String getDataVerificationCode() {
		return dataVerificationCode;
	}

	public void setDataVerificationCode(String dataVerificationCode) {
		this.dataVerificationCode = dataVerificationCode;
	}

	public String getIcDerPK() {
		return icDerPK;
	}

	public void setIcDerPK(String icDerPK) {
		this.icDerPK = icDerPK;
	}

	public String getRootKeyVersion() {
		return rootKeyVersion;
	}

	public void setRootKeyVersion(String rootKeyVersion) {
		this.rootKeyVersion = rootKeyVersion;
	}

	public String getKeyFormat() {
		return keyFormat;
	}

	public void setKeyFormat(String keyFormat) {
		this.keyFormat = keyFormat;
	}

	public String getAlgorithmMode() {
		return algorithmMode;
	}

	public void setAlgorithmMode(String algorithmMode) {
		this.algorithmMode = algorithmMode;
	}

	public String getIV() {
		return IV;
	}

	public void setIV(String iV) {
		IV = iV;
	}

 	public String getDst_IV() {
		return dst_IV;
	}

	public void setDst_IV(String dst_iv) {
		this.dst_IV = dst_iv;
	}

	
	public String getSrcKeyName() {
		return srcKeyName;
	}

	public void setSrcKeyName(String srcKeyName) {
		this.srcKeyName = srcKeyName;
	}

	public String getSrcKeyVersion() {
		return srcKeyVersion;
	}

	public void setSrcKeyVersion(String srcKeyVersion) {
		this.srcKeyVersion = srcKeyVersion;
	}

	public String getSrcMode() {
		return srcMode;
	}

	public void setSrcMode(String srcMode) {
		this.srcMode = srcMode;
	}

	public String getDstKeyName() {
		return dstKeyName;
	}

	public void setDstKeyName(String dstKeyName) {
		this.dstKeyName = dstKeyName;
	}

	public String getDstKeyVersion() {
		return dstKeyVersion;
	}

	public void setDstKeyVersion(String dstKeyVersion) {
		this.dstKeyVersion = dstKeyVersion;
	}

	public String getDstMode() {
		return dstMode;
	}

	public void setDstMode(String dstMode) {
		this.dstMode = dstMode;
	}

	public String getSrcCiphertext() {
		return srcCiphertext;
	}

	public void setSrcCiphertext(String srcCiphertext) {
		this.srcCiphertext = srcCiphertext;
	}

	public String getEncMode() {
		return encMode;
	}

	public void setEncMode(String encMode) {
		this.encMode = encMode;
	}

	public String getCertName() {
		return certName;
	}

	public void setCertName(String certName) {
		this.certName = certName;
	}

	public String getCertValue() {
		return certValue;
	}

	public void setCertValue(String certValue) {
		this.certValue = certValue;
	}

	public String getDerPK() {
		return derPK;
	}

	public void setDerPK(String derPK) {
		this.derPK = derPK;
	}

	public String getCompM() {
		return compM;
	}

	public void setCompM(String compM) {
		this.compM = compM;
	}

	public String getCompD() {
		return compD;
	}

	public void setCompD(String compD) {
		this.compD = compD;
	}

	public String getCompP() {
		return compP;
	}

	public void setCompP(String compP) {
		this.compP = compP;
	}

	public String getCompQ() {
		return compQ;
	}

	public void setCompQ(String compQ) {
		this.compQ = compQ;
	}

	public String getCompDMP1() {
		return compDMP1;
	}

	public void setCompDMP1(String compDMP1) {
		this.compDMP1 = compDMP1;
	}

	public String getCompDMQ1() {
		return compDMQ1;
	}

	public void setCompDMQ1(String compDMQ1) {
		this.compDMQ1 = compDMQ1;
	}

	public String getCompCOEF() {
		return compCOEF;
	}

	public void setCompCOEF(String compCOEF) {
		this.compCOEF = compCOEF;
	}

	public String getVkBykek() {
		return vkBykek;
	}

	public void setVkBykek(String vkBykek) {
		this.vkBykek = vkBykek;
	}

	public String getLastICPK() {
		return lastICPK;
	}

	public void setLastICPK(String lastICPK) {
		this.lastICPK = lastICPK;
	}

	public String getSignStaticData() {
		return signStaticData;
	}

	public void setSignStaticData(String signStaticData) {
		this.signStaticData = signStaticData;
	}

	public String getSignCertData() {
		return signCertData;
	}

	public void setSignCertData(String signCertData) {
		this.signCertData = signCertData;
	}

	public String getDstCiphertext() {
		return dstCiphertext;
	}

	public void setDstCiphertext(String dstCiphertext) {
		this.dstCiphertext = dstCiphertext;
	}

	public String getPk() {
		return pk;
	}

	public void setPk(String pk) {
		this.pk = pk;
	}
	
	public String getVk() {
		return vk;
	}

	public void setVk(String vk) {
		this.vk = vk;
	}

	public String getAuthCodeLen() {
		return authCodeLen;
	}

	public void setAuthCodeLen(String authCodeLen) {
		this.authCodeLen = authCodeLen;
	}

	public String getAuthCodeType() {
		return authCodeType;
	}

	public void setAuthCodeType(String authCodeType) {
		this.authCodeType = authCodeType;
	}

	public String getDiscreteNum() {
		return discreteNum;
	}

	public void setDiscreteNum(String discreteNum) {
		this.discreteNum = discreteNum;
	}

	public String getDiscreteData() {
		return discreteData;
	}

	public void setDiscreteData(String discreteData) {
		this.discreteData = discreteData;
	}

	public String getSessionData() {
		return sessionData;
	}

	public void setSessionData(String sessionData) {
		this.sessionData = sessionData;
	}

	public String getTermType() {
		return termType;
	}

	public void setTermType(String termType) {
		this.termType = termType;
	}

	public String getTermID() {
		return termID;
	}

	public void setTermID(String termID) {
		this.termID = termID;
	}

	public String getAuthCode() {
		return authCode;
	}

	public void setAuthCode(String authCode) {
		this.authCode = authCode;
	}

	public String getKeyPlatformID() {
		return keyPlatformID;
	}

	public void setKeyPlatformID(String keyPlatformID) {
		this.keyPlatformID = keyPlatformID;
	}

	public void setIv_mac(String iv_mac) {
		this.iv_mac = iv_mac;
	}

	public String getInScheme() {
		return inScheme;
	}

	public void setInScheme(String inScheme) {
		this.inScheme = inScheme;
	}

	public String getInGC_Data() {
		return inGC_Data;
	}

	public void setInGC_Data(String inGC_Data) {
		this.inGC_Data = inGC_Data;
	}

	public String getInKeyFlag() {
		return inKeyFlag;
	}

	public void setInKeyFlag(String inKeyFlag) {
		this.inKeyFlag = inKeyFlag;
	}

	public String getInKeyIndex() {
		return inKeyIndex;
	}

	public void setInKeyIndex(String inKeyIndex) {
		this.inKeyIndex = inKeyIndex;
	}

	public String getInKeyName() {
		return inKeyName;
	}

	public void setInKeyName(String inKeyName) {
		this.inKeyName = inKeyName;
	}

	public String getInDiscreteNum() {
		return inDiscreteNum;
	}

	public void setInDiscreteNum(String inDiscreteNum) {
		this.inDiscreteNum = inDiscreteNum;
	}

	public String getInDiscreteData() {
		return inDiscreteData;
	}

	public void setInDiscreteData(String inDiscreteData) {
		this.inDiscreteData = inDiscreteData;
	}

	public String getOutScheme() {
		return outScheme;
	}

	public void setOutScheme(String outScheme) {
		this.outScheme = outScheme;
	}

	public String getOutGC_Data() {
		return outGC_Data;
	}

	public void setOutGC_Data(String outGC_Data) {
		this.outGC_Data = outGC_Data;
	}

	public String getOutKeyFlag() {
		return outKeyFlag;
	}

	public void setOutKeyFlag(String outKeyFlag) {
		this.outKeyFlag = outKeyFlag;
	}

	public String getOutKeyIndex() {
		return outKeyIndex;
	}

	public void setOutKeyIndex(String outKeyIndex) {
		this.outKeyIndex = outKeyIndex;
	}

	public String getOutKeyName() {
		return outKeyName;
	}

	public void setOutKeyName(String outKeyName) {
		this.outKeyName = outKeyName;
	}

	public String getOutDiscreteNum() {
		return outDiscreteNum;
	}

	public void setOutDiscreteNum(String outDiscreteNum) {
		this.outDiscreteNum = outDiscreteNum;
	}

	public String getOutDiscreteData() {
		return outDiscreteData;
	}

	public void setOutDiscreteData(String outDiscreteData) {
		this.outDiscreteData = outDiscreteData;
	}

	public String getOriAccNo() {
		return oriAccNo;
	}

	public void setOriAccNo(String oriAccNo) {
		this.oriAccNo = oriAccNo;
	}

	public String getDesAccNo() {
		return desAccNo;
	}

	public void setDesAccNo(String desAccNo) {
		this.desAccNo = desAccNo;
	}

	public String getOriPIN() {
		return oriPIN;
	}

	public void setOriPIN(String oriPIN) {
		this.oriPIN = oriPIN;
	}
	
	public String getPinOfSM3() {
	return PinOfSM3;
	}
	
	public void setPinOfSM3(String PinOfSM3) {
		this.PinOfSM3 = PinOfSM3;
	}

	public String getDesPIN() {
		return desPIN;
	}

	public void setDesPIN(String desPIN) {
		this.desPIN = desPIN;
	}

	public String getOriPINBlock() {
		return oriPINBlock;
	}

	public void setOriPINBlock(String oriPINBlock) {
		this.oriPINBlock = oriPINBlock;
	}

	public String getKeyIndex() {
		return keyIndex;
	}

	public void setKeyIndex(String keyIndex) {
		this.keyIndex = keyIndex;
	}

	public String getKeyDiscreteData() {
		return keyDiscreteData;
	}

	public void setKeyDiscreteData(String keyDiscreteData) {
		this.keyDiscreteData = keyDiscreteData;
	}

	public String getKeyDiscreteNum() {
		return keyDiscreteNum;
	}

	public void setKeyDiscreteNum(String keyDiscreteNum) {
		this.keyDiscreteNum = keyDiscreteNum;
	}

	public String getGC_Data() {
		return GC_Data;
	}

	public void setGC_Data(String gC_Data) {
		GC_Data = gC_Data;
	}

	public String getEncryptFlag() {
		return encryptFlag;
	}

	public void setEncryptFlag(String encryptFlag) {
		this.encryptFlag = encryptFlag;
	}

	public String getEncryptAlgorithmID() {
		return encryptAlgorithmID;
	}

	public void setEncryptAlgorithmID(String encryptAlgorithmID) {
		this.encryptAlgorithmID = encryptAlgorithmID;
	}

	public String getMacFlag() {
		return macFlag;
	}

	public void setMacFlag(String macFlag) {
		this.macFlag = macFlag;
	}

	public String getMacAlgorithmID() {
		return macAlgorithmID;
	}

	public void setMacAlgorithmID(String macAlgorithmID) {
		this.macAlgorithmID = macAlgorithmID;
	}

	public String getIv_mac() {
		return iv_mac;
	}

	public void setIvmac(String iv_mac) {
		this.iv_mac = iv_mac;
	}

	public String getMacFillData() {
		return macFillData;
	}

	public void setMacFillData(String macFillData) {
		this.macFillData = macFillData;
	}

	public String getEncFillData() {
		return encFillData;
	}

	public void setEncFillData(String encFillData) {
		this.encFillData = encFillData;
	}

	public String getScheme() {
		return scheme;
	}

	public void setScheme(String scheme) {
		this.scheme = scheme;
	}

	public String getRootKeyName() {
		return rootKeyName;
	}

	public void setRootKeyName(String rootKeyName) {
		this.rootKeyName = rootKeyName;
	}

	public String getRootDiscreteData() {
		return rootDiscreteData;
	}

	public void setRootDiscreteData(String rootDiscreteData) {
		this.rootDiscreteData = rootDiscreteData;
	}

	public String getPkType() {
		return pkType;
	}

	public void setPkType(String pkType) {
		this.pkType = pkType;
	}

	public String getProtectKeyName() {
		return protectKeyName;
	}

	public void setProtectKeyName(String protectKeyName) {
		this.protectKeyName = protectKeyName;
	}

	public String getPkDiscreteData() {
		return pkDiscreteData;
	}

	public void setPkDiscreteData(String pkDiscreteData) {
		this.pkDiscreteData = pkDiscreteData;
	}

	public String getSessionFlag() {
		return sessionFlag;
	}

	public void setSessionFlag(String sessionFlag) {
		this.sessionFlag = sessionFlag;
	}

	public String getSessionFactor() {
		return sessionFactor;
	}

	public void setSessionFactor(String sessionFactor) {
		this.sessionFactor = sessionFactor;
	}

	public String getIv_cbc() {
		return iv_cbc;
	}

	public void setIv_cbc(String iv_cbc) {
		this.iv_cbc = iv_cbc;
	}

	public String getEncFillOffset() {
		return encFillOffset;
	}

	public void setEncFillOffset(String encFillOffset) {
		this.encFillOffset = encFillOffset;
	}

	public String getMacFillOffset() {
		return macFillOffset;
	}

	public void setMacFillOffset(String macFillOffset) {
		this.macFillOffset = macFillOffset;
	}

	public String getRootDiscreteNum() {
		return rootDiscreteNum;
	}

	public void setRootDiscreteNum(String rootDiscreteNum) {
		this.rootDiscreteNum = rootDiscreteNum;
	}

	public String getPkDiscreteNum() {
		return pkDiscreteNum;
	}

	public void setPkDiscreteNum(String pkDiscreteNum) {
		this.pkDiscreteNum = pkDiscreteNum;
	}

	public String getPkcs7Env() {
		return pkcs7Env;
	}

	public void setPkcs7Env(String pkcs7Env) {
		this.pkcs7Env = pkcs7Env;
	}

	public String getCertID() {
		return certID;
	}

	public void setCertID(String certID) {
		this.certID = certID;
	}

	public String getP7bFileName() {
		return p7bFileName;
	}

	public void setP7bFileName(String p7bFileName) {
		this.p7bFileName = p7bFileName;
	}

	public String getBankID() {
		return bankID;
	}

	public void setBankID(String bankID) {
		this.bankID = bankID;
	}

	public String getPfxFileName() {
		return pfxFileName;
	}

	public void setPfxFileName(String pfxFileName) {
		this.pfxFileName = pfxFileName;
	}

	public String getPix() {
		return pix;
	}

	public void setPix(String pix) {
		this.pix = pix;
	}

	public String getPasswd() {
		return passwd;
	}

	public void setPasswd(String passwd) {
		this.passwd = passwd;
	}

	public String getCertVersion() {
		return certVersion;
	}

	public void setCertVersion(String certVersion) {
		this.certVersion = certVersion;
	}

	public String getCiperData() {
		return ciperData;
	}

	public void setCiperData(String ciperData) {
		this.ciperData = ciperData;
	}

	public String getArpc() {
		return arpc;
	}

	public void setArpc(String arpc) {
		this.arpc = arpc;
	}

	public String getVerifyArqc() {
		return verifyArqc;
	}

	public void setVerifyArqc(String verifyArqc) {
		this.verifyArqc = verifyArqc;
	}

	public String getArc() {
		return arc;
	}

	public void setArc(String arc) {
		this.arc = arc;
	}

	public String getPan() {
		return pan;
	}

	public void setPan(String pan) {
		this.pan = pan;
	}

	public String getAtc() {
		return atc;
	}

	public void setAtc(String atc) {
		this.atc = atc;
	}

	public String getArqcData() {
		return arqcData;
	}

	public void setArqcData(String arqcData) {
		this.arqcData = arqcData;
	}

	public String getArqc() {
		return arqc;
	}

	public void setArqc(String arqc) {
		this.arqc = arqc;
	}

	public String getIccType() {
		return iccType;
	}

	public void setIccType(String iccType) {
		this.iccType = iccType;
	}

	public String getVersion() {
		return version;
	}

	public void setVersion(String version) {
		this.version = version;
	}
	public String getPinByZpk() {
		return pinByZpk;
	}

	public void setPinByZpk(String pinByZpk) {
		this.pinByZpk = pinByZpk;
	}

	public String getPinByZPK() {
		return pinByZPK;
	}

	public void setPinByZPK(String pinByZPK) {
		this.pinByZPK = pinByZPK;
	}

	public String getPinByZPK2() {
		return pinByZPK2;
	}

	public void setPinByZPK2(String pinByZPK2) {
		this.pinByZPK2 = pinByZPK2;
	}

	public String getUniqueID() {
		return uniqueID;
	}

	public void setUniqueID(String uniqueID) {
		this.uniqueID = uniqueID;
	}

	public String getPkKeyName() {
		return pkKeyName;
	}

	public void setPkKeyName(String pkKeyName) {
		this.pkKeyName = pkKeyName;
	}

	public String getZpkKeyName() {
		return zpkKeyName;
	}

	public void setZpkKeyName(String zpkKeyName) {
		this.zpkKeyName = zpkKeyName;
	}

	public String getPinByPK() {
		return pinByPK;
	}

	public void setPinByPK(String pinByPK) {
		this.pinByPK = pinByPK;
	}

	public String getCipherDataLen() {
		return cipherDataLen;
	}

	public void setCipherDataLen(String cipherDataLen) {
		this.cipherDataLen = cipherDataLen;
	}

	public String getCipherData() {
		return cipherData;
	}

	public void setCipherData(String cipherData) {
		this.cipherData = cipherData;
	}

	public String getPlainData() {
		return plainData;
	}

	public void setPlainData(String plainData) {
		this.plainData = plainData;
	}

	public String getSign() {
		return sign;
	}

	public void setSign(String sign) {
		this.sign = sign;
	}

	public String getHashID() {
		return hashID;
	}

	public void setHashID(String hashID) {
		this.hashID = hashID;
	}

	public String getUserID() {
		return userID;
	}

	public void setUserID(String userID) {
		this.userID = userID;
	}

	public String getDataFillMode() {
		return dataFillMode;
	}

	public void setDataFillMode(String dataFillMode) {
		this.dataFillMode = dataFillMode;
	}

	public String getDataLen() {
		return dataLen;
	}

	public void setDataLen(String dataLen) {
		this.dataLen = dataLen;
	}

	public String getIv() {
		return iv;
	}

	public void setIv(String iv) {
		this.iv = iv;
	}
	

	public String getKeyValue1() {
		return keyValue1;
	}

	public void setKeyValue1(String keyValue1) {
		this.keyValue1 = keyValue1;
	}

	public String getMac() {
		return mac;
	}

	public void setMac(String mac) {
		this.mac = mac;
	}

	public String getDataType() {
		return dataType;
	}

	public void setDataType(String dataType) {
		this.dataType = dataType;
	}

	public String getClearPin() {
		return clearPin;
	}

	public void setClearPin(String clearPin) {
		this.clearPin = clearPin;
	}

	public String getReferenceNumber() {
		return referenceNumber;
	}

	public void setReferenceNumber(String referenceNumber) {
		this.referenceNumber = referenceNumber;
	}

	public String getCheckFlag1() {
		return checkFlag1;
	}

	public void setCheckFlag1(String checkFlag1) {
		this.checkFlag1 = checkFlag1;
	}

	public String getCheckFlag2() {
		return checkFlag2;
	}

	public void setCheckFlag2(String checkFlag2) {
		this.checkFlag2 = checkFlag2;
	}

	public String getPinBlockByLMK() {
		return pinBlockByLMK;
	}

	public void setPinBlockByLMK(String pinBlockByLMK) {
		this.pinBlockByLMK = pinBlockByLMK;
	}

	public String getKeyNameOfPVK() {
		return keyNameOfPVK;
	}

	public void setKeyNameOfPVK(String keyNameOfPVK) {
		this.keyNameOfPVK = keyNameOfPVK;
	}

	public String getKeyName1() {
		return keyName1;
	}

	public void setKeyName1(String keyName1) {
		this.keyName1 = keyName1;
	}

	public String getKeyName2() {
		return keyName2;
	}

	public void setKeyName2(String keyName2) {
		this.keyName2 = keyName2;
	}

	public String getAccNo1() {
		return accNo1;
	}

	public void setAccNo1(String accNo1) {
		this.accNo1 = accNo1;
	}

	public String getAccNo2() {
		return accNo2;
	}

	public void setAccNo2(String accNo2) {
		this.accNo2 = accNo2;
	}

	public String getFormat1() {
		return format1;
	}

	public void setFormat1(String format1) {
		this.format1 = format1;
	}

	public String getFormat2() {
		return format2;
	}

	public void setFormat2(String format2) {
		this.format2 = format2;
	}

	public String getCVV() {
		return CVV;
	}

	public void setCVV(String cVV) {
		CVV = cVV;
	}

	public String getCheckData() {
		return checkData;
	}

	public void setCheckData(String checkData) {
		this.checkData = checkData;
	}

	public String getCheckData2() {
		return checkData2;
	}

	public void setCheckData2(String checkData2) {
		this.checkData2 = checkData2;
	}
	
	public String getDecimalFlag() {
		return decimalFlag;
	}

	public void setDecimalFlag(String decimalFlag) {
		this.decimalFlag = decimalFlag;
	}
	
	public String getDecimalTable() {
		return decimalTable;
	}

	public void setDecimalTable(String decimalTable) {
		this.decimalTable = decimalTable;
	}

	public String getPVV() {
		return PVV;
	}

	public void setPVV(String pVV) {
		PVV = pVV;
	}

	public String getExpirationDate() {
		return expirationDate;
	}

	public void setExpirationDate(String expirationDate) {
		this.expirationDate = expirationDate;
	}

	public String getServiceCode() {
		return serviceCode;
	}

	public void setServiceCode(String serviceCode) {
		this.serviceCode = serviceCode;
	}

	public String getMinPinLen() {
		return minPinLen;
	}

	public void setMinPinLen(String minPinLen) {
		this.minPinLen = minPinLen;
	}

	public String getCheckFlag() {
		return checkFlag;
	}

	public void setCheckFlag(String checkFlag) {
		this.checkFlag = checkFlag;
	}

	public String getCheckData1() {
		return checkData1;
	}

	public void setCheckData1(String checkData1) {
		this.checkData1 = checkData1;
	}


	public void setCheckPINByZpk(String checkPINByZpk) {
		this.checkPINByZpk = checkPINByZpk;
	}
	
	public String getCheckPINByZpk() {
		return checkPINByZpk;
	}
	
	public void setPinFormat(String pinFormat) {
		this.pinFormat = pinFormat;
	}
	
	public String getPinFormat() {
		return pinFormat;
	}
	
	public void setRuleOfPIN(String ruleOfPIN) {
		this.ruleOfPIN = ruleOfPIN;
	}
	
	public String getRuleOfPIN() {
		return ruleOfPIN;
	}
	
	public void setResultOfCheck(String resultOfCheck) {
		this.resultOfCheck = resultOfCheck;
	}
	
	public String getResultOfCheck() {
		return resultOfCheck;
	}
	
	public String getKeyNameOfZPK() {
		return keyNameOfZPK;
	}

	public void setKeyNameOfZPK(String keyNameOfZPK) {
		this.keyNameOfZPK = keyNameOfZPK;
	}

	public String getPinLen() {
		return pinLen;
	}

	public void setPinLen(String pinLen) {
		this.pinLen = pinLen;
	}

	public String getPinOffset() {
		return pinOffset;
	}

	public void setPinOffset(String pinOffset) {
		this.pinOffset = pinOffset;
	}

	public String getOrganizationName() {
		return organizationName;
	}

	public void setOrganizationName(String organizationName) {
		this.organizationName = organizationName;
	}

	public String getVkValue() {
		return vkValue;
	}

	public void setVkValue(String vkValue) {
		this.vkValue = vkValue;
	}

	public String getPkValue() {
		return pkValue;
	}

	public void setPkValue(String pkValue) {
		this.pkValue = pkValue;
	}

	public String getVkStoreLocation() {
		return vkStoreLocation;
	}

	public void setVkStoreLocation(String vkStoreLocation) {
		this.vkStoreLocation = vkStoreLocation;
	}

	public String getVkIndex() {
		return vkIndex;
	}

	public void setVkIndex(String vkIndex) {
		this.vkIndex = vkIndex;
	}

	public String getPkExponent() {
		return pkExponent;
	}

	public void setPkExponent(String pkExponent) {
		this.pkExponent = pkExponent;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getCreatorType() {
		return creatorType;
	}

	public void setCreatorType(String creatorType) {
		this.creatorType = creatorType;
	}

	public String getCreator() {
		return creator;
	}

	public void setCreator(String creator) {
		this.creator = creator;
	}

	public String getCreateTime() {
		return createTime;
	}

	public void setCreateTime(String createTime) {
		this.createTime = createTime;
	}

	public String getKeyUpdateTime() {
		return keyUpdateTime;
	}

	public void setKeyUpdateTime(String keyUpdateTime) {
		this.keyUpdateTime = keyUpdateTime;
	}

	public String getUsingUnit() {
		return usingUnit;
	}

	public void setUsingUnit(String usingUnit) {
		this.usingUnit = usingUnit;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public String getAppendPrintNum() {
		return appendPrintNum;
	}

	public void setAppendPrintNum(String appendPrintNum) {
		this.appendPrintNum = appendPrintNum;
	}

	public String getFormatName() {
		return formatName;
	}

	public void setFormatName(String formatName) {
		this.formatName = formatName;
	}

	public String getNumOfComponent() {
		return numOfComponent;
	}

	public void setNumOfComponent(String numOfComponent) {
		this.numOfComponent = numOfComponent;
	}

	public String getProtectFlag() {
		return protectFlag;
	}

	public void setProtectFlag(String protectFlag) {
		this.protectFlag = protectFlag;
	}

	public String getCheckValue() {
		return checkValue;
	}

	public void setCheckValue(String checkValue) {
		this.checkValue = checkValue;
	}

	public String getKeyGroup() {
		return keyGroup;
	}

	public void setKeyGroup(String keyGroup) {
		this.keyGroup = keyGroup;
	}

	public String getKeyType() {
		return keyType;
	}

	public void setKeyType(String keyType) {
		this.keyType = keyType;
	}

	public String getKeyLen() {
		return keyLen;
	}

	public void setKeyLen(String keyLen) {
		this.keyLen = keyLen;
	}

	public String getUpdateKeyFlag() {
		return updateKeyFlag;
	}

	public void setUpdateKeyFlag(String updateKeyFlag) {
		this.updateKeyFlag = updateKeyFlag;
	}

	public String getOldVersionKeyIsUsed() {
		return oldVersionKeyIsUsed;
	}

	public void setOldVersionKeyIsUsed(String oldVersionKeyIsUsed) {
		this.oldVersionKeyIsUsed = oldVersionKeyIsUsed;
	}

	public String getInputFlag() {
		return inputFlag;
	}

	public void setInputFlag(String inputFlag) {
		this.inputFlag = inputFlag;
	}

	public String getCheckvalue() {
		return CheckValue;
	}

	public void setCheckvalue(String CheckValue) {
		this.CheckValue = CheckValue;
	}
	
	
	public String getOutputFlag() {
		return outputFlag;
	}

	public void setOutputFlag(String outputFlag) {
		this.outputFlag = outputFlag;
	}

	public String getEffectiveDays() {
		return effectiveDays;
	}

	public void setEffectiveDays(String effectiveDays) {
		this.effectiveDays = effectiveDays;
	}

	public String getEnabled() {
		return enabled;
	}

	public void setEnabled(String enabled) {
		this.enabled = enabled;
	}

	public String getActiveDate() {
		return activeDate;
	}

	public void setActiveDate(String activeDate) {
		this.activeDate = activeDate;
	}

	public String getKeyApplyPlatform() {
		return keyApplyPlatform;
	}

	public void setKeyApplyPlatform(String keyApplyPlatform) {
		this.keyApplyPlatform = keyApplyPlatform;
	}

	public String getKeyDistributePlatform() {
		return keyDistributePlatform;
	}

	public void setKeyDistributePlatform(String keyDistributePlatform) {
		this.keyDistributePlatform = keyDistributePlatform;
	}

	public String getExportFlag() {
		return exportFlag;
	}

	public void setExportFlag(String exportFlag) {
		this.exportFlag = exportFlag;
	}

	public String getExportLmkKey() {
		return exportLmkKey;
	}

	public void setExportLmkKey(String exportLmkKey) {
		this.exportLmkKey = exportLmkKey;
	}

	public String getProtectKey() {
		return protectKey;
	}

	public void setProtectKey(String protectKey) {
		this.protectKey = protectKey;
	}

	public String getHsmCmdRes() {
		return hsmCmdRes;
	}

	public void setHsmCmdRes(String hsmCmdRes) {
		this.hsmCmdRes = hsmCmdRes;
	}

	public String getHsmCmdReq() {
		return hsmCmdReq;
	}

	public void setHsmCmdReq(String hsmCmdReq) {
		this.hsmCmdReq = hsmCmdReq;
	}

	public String getMode() {
		return mode;
	}

	public void setMode(String mode) {
		this.mode = mode;
	}

	public String getKeyName() {
		return keyName;
	}

	public void setKeyName(String keyName) {
		this.keyName = keyName;
	}

	public String getAlgorithmID() {
		return algorithmID;
	}

	public void setAlgorithmID(String algorithmID) {
		this.algorithmID = algorithmID;
	}

	public String getFillMode() {
		return fillMode;
	}

	public void setFillMode(String fillMode) {
		this.fillMode = fillMode;
	}

	public String getData() {
		return data;
	}

	public void setData(String data) {
		this.data = data;
	}

	public String getPlainPin() {
		return plainPin;
	}

	public void setPlainPin(String plainPin) {
		this.plainPin = plainPin;
	}

	public String getPinBlock() {
		return pinBlock;
	}

	public void setPinBlock(String pinBlock) {
		this.pinBlock = pinBlock;
	}

	public String getAccNo() {
		return accNo;
	}

	public void setAccNo(String accNo) {
		this.accNo = accNo;
	}

	public String getFormat() {
		return format;
	}

	public void setFormat(String format) {
		this.format = format;
	}

	public String getHsmIP() {
		return hsmIP;
	}

	public void setHsmIP(String hsmIP) {
		this.hsmIP = hsmIP;
	}

	public String getAscFlag() {
		return ascFlag;
	}

	public void setAscFlag(String ascFlag) {
		this.ascFlag = ascFlag;
	}

	public String getLenOfMsgHead() {
		return lenOfMsgHead;
	}

	public void setLenOfMsgHead(String lenOfMsgHead) {
		this.lenOfMsgHead = lenOfMsgHead;
	}

	public String getKeyValue2() {
		return keyValue2;
	}

	public void setKeyValue2(String keyValue2) {
		this.keyValue2 = keyValue2;
	}

	public String getKeyValue() {
		return keyValue;
	}

	public void setKeyValue(String keyValue) {
		this.keyValue = keyValue;
	}

	public String getDigest() {
		return digest;
	}

	public void setDigest(String digest) {
		this.digest = digest;
	}

	public String getKeyID() {
		return keyID;
	}

	public void setKeyID(String keyID) {
		this.keyID = keyID;
	}

	public String getKekName() {
		return kekName;
	}

	public void setKekName(String kekName) {
		this.kekName = kekName;
	}

	public String getMasterKey() {
		return masterKey;
	}

	public void setMasterKey(String masterKey) {
		this.masterKey = masterKey;
	}

	public String getDivData() {
		return divData;
	}

	public void setDivData(String divData) {
		this.divData = divData;
	}

	public String getKeyByPk() {
		return keyByPk;
	}

	public void setKeyByPk(String keyByPk) {
		this.keyByPk = keyByPk;
	}
	
	public String getCFYJ() {
		return CFYJ;
	}

	public void setCFYJ(String CFYJ) {
		this.CFYJ = CFYJ;
	}
	
	public String getPinFactor() {
		return pinFactor;
	}

	public void setPinFactor(String pinFactor) {
		this.pinFactor = pinFactor;
	}
	
	public String getSha1() {
		return sha1;
	}

	public void setSha1(String sha1) {
		this.sha1 = sha1;
	}

	public String getUniqueIDLen() {
		return uniqueIDLen;
	}

	public void setUniqueIDLen(String uniqueIDLen) {
		this.uniqueIDLen = uniqueIDLen;
	}

	public String getEncryptFillData() {
		return encryptFillData;
	}

	public void setEncryptFillData(String encryptFillData) {
		this.encryptFillData = encryptFillData;
	}

	public String getEncryptFillOffset() {
		return encryptFillOffset;
	}

	public void setEncryptFillOffset(String encryptFillOffset) {
		this.encryptFillOffset = encryptFillOffset;
	}

	public String getIvMac() {
		return ivMac;
	}

	public void setIvMac(String ivMac) {
		this.ivMac = ivMac;
	}

	public String getMacData() {
		return macData;
	}

	public void setMacData(String macData) {
		this.macData = macData;
	}

	public String getMacOffset() {
		return macOffset;
	}

	public void setMacOffset(String macOffset) {
		this.macOffset = macOffset;
	}

	public String getCriperData() {
		return criperData;
	}

	public void setCriperData(String criperData) {
		this.criperData = criperData;
	}

	public String getZekKeyName1() {
		return zekKeyName1;
	}

	public void setZekKeyName1(String zekKeyName1) {
		this.zekKeyName1 = zekKeyName1;
	}

	public String getZekKeyName2() {
		return zekKeyName2;
	}

	public void setZekKeyName2(String zekKeyName2) {
		this.zekKeyName2 = zekKeyName2;
	}

	public String getMkDvsData() {
		return mkDvsData;
	}

	public void setMkDvsData(String mkDvsData) {
		this.mkDvsData = mkDvsData;
	}

	public String getPkDvsData() {
		return pkDvsData;
	}

	public void setPkDvsData(String pkDvsData) {
		this.pkDvsData = pkDvsData;
	}	
	
	public String getOriKeyName() {
		return oriKeyName;
	}

	public void setOriKeyName(String oriKeyName) {
		this.oriKeyName = oriKeyName;
	}
	
	public String getDesKeyName() {
		return desKeyName;
	}

	public void setDesKeyName(String desKeyName) {
		this.desKeyName = desKeyName;
	}
	
	public String getOriFormat() {
		return oriFormat;
	}

	public void setOriFormat(String oriFormat) {
		this.oriFormat = oriFormat;
	}
	
	public String getDesFormat() {
		return desFormat;
	}

	public void setDesFormat(String desFormat) {
		this.desFormat = desFormat;
	}
	
	public String getIdLen() {
		return idLen;
	}

	public void setIdLen(String idLen) {
		this.idLen = idLen;
	}
	
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}
	
	public String getChangeFlag() {
		return changeFlag;
	}

	public void setChangeFlag(String changeFlag) {
		this.changeFlag = changeFlag;
	}
	
	public String getSM2KeyName() {
		return SM2KeyName;
	}

	public void setSM2KeyName(String SM2KeyName) {
		this.SM2KeyName = SM2KeyName;
	}
	
	public void setRandData(String randData) {
		this.randData = randData;
	}
	
	public String getRandData() {
		return randData;
	}
	
	public String getZpk1ByPk() {
		return zpk1ByPk;
	}
	
	public void setZpk1ByPk(String zpk1ByPk) {
		this.zpk1ByPk = zpk1ByPk;
	}
	
	public String getVkName() {
		return vkName;
	}

	public void setVkName(String vkName) {
		this.vkName = vkName;
	}
	
	public String getZpk2Name() {
		return zpk2Name;
	}

	public void setZpk2Name(String zpk2Name) {
		this.zpk2Name = zpk2Name;
	}
	
	public String getPinBlock1() {
		return pinBlock1;
	}

	public void setPinBlock1(String pinBlock1) {
		this.pinBlock1 = pinBlock1;
	}
	
	public String getSrcAccNo() {
		return srcAccNo;
	}

	public void setSrcAccNo(String srcAccNo) {
		this.srcAccNo = srcAccNo;
	}
	
	public String getPinSoftEncrypt() {
		return pinSoftEncrypt;
	}

	public void setPinSoftEncrypt(String pinSoftEncrypt) {
		this.pinSoftEncrypt = pinSoftEncrypt;
	}
	
	public String getOriName() {
		return oriName;
	}

	public void setOriName(String oriName) {
		this.oriName = oriName;
	}

	public String getDstName() {
		return dstName;
	}

	public void setDstName(String dstName) {
		this.dstName = dstName;
	}
	public String getDstAccNo() {
		return dstAccNo;
	}

	public void setDstAccNo(String dstAccNo) {
		this.dstAccNo = dstAccNo;
	}
	public String getDesPinBlock() {
		return desPinBlock;
	}

	public void setDesPinBlock(String desPinBlock) {
		this.desPinBlock = desPinBlock;
	}

	public String getComponent1() {
		return component1;
	}

	public void setComponent1(String component1) {
		this.component1 = component1;
	}

	public String getComponent2() {
		return component2;
	}

	public void setComponent2(String component2) {
		this.component2 = component2;
	}

	public String getComponent3() {
		return component3;
	}

	public void setComponent3(String component3) {
		this.component3 = component3;
	}

	public String getComponent4() {
		return component4;
	}

	public void setComponent4(String component4) {
		this.component4 = component4;
	}

	public String getComponent5() {
		return component5;
	}

	public void setComponent5(String component5) {
		this.component5 = component5;
	}

	public String getComponent6() {
		return component6;
	}

	public void setComponent6(String component6) {
		this.component6 = component6;
	}

	public String getComponent7() {
		return component7;
	}

	public void setComponent7(String component7) {
		this.component7 = component7;
	}

	public String getComponent8() {
		return component8;
	}

	public void setComponent8(String component8) {
		this.component8 = component8;
	}

	public String getComponent9() {
		return component9;
	}

	public void setComponent9(String component9) {
		this.component9 = component9;
	}

	public String getKeyValue3() {
		return keyValue3;
	}

	public void setKeyValue3(String keyValue3) {
		this.keyValue3 = keyValue3;
	}

	public String getFullKeyName1() {
		return fullKeyName1;
	}

	public void setFullKeyName1(String fullKeyName1) {
		this.fullKeyName1 = fullKeyName1;
	}

	public String getFullKeyName2() {
		return fullKeyName2;
	}

	public void setFullKeyName2(String fullKeyName2) {
		this.fullKeyName2 = fullKeyName2;
	}

	public String getFullKeyName() {
		return fullKeyName;
	}

	public void setFullKeyName(String fullKeyName) {
		this.fullKeyName = fullKeyName;
	}

	public String getLenOfMacData() {
		return lenOfMacData;
	}

	public void setLenOfMacData(String lenOfMacData) {
		this.lenOfMacData = lenOfMacData;
	}

	

	public String getKeyByZmk() {
		return keyByZmk;
	}

	public void setKeyByZmk(String keyByZmk) {
		this.keyByZmk = keyByZmk;
	}

	public String getZekName() {
		return zekName;
	}

	public void setZekName(String zekName) {
		this.zekName = zekName;
	}

	public String getEncFlag() {
		return encFlag;
	}

	public void setEncFlag(String encFlag) {
		this.encFlag = encFlag;
	}

	public String getPinByLmk() {
		return pinByLmk;
	}

	public void setPinByLmk(String pinByLmk) {
		this.pinByLmk = pinByLmk;
	}

	public String getAccout() {
		return accout;
	}

	public void setAccout(String accout) {
		this.accout = accout;
	}

	public String getResPinFormat() {
		return resPinFormat;
	}

	public void setResPinFormat(String resPinFormat) {
		this.resPinFormat = resPinFormat;
	}

	public String getParameter() {
		return parameter;
	}

	public void setParameter(String parameter) {
		this.parameter = parameter;
	}

	public String getResPinBlock() {
		return resPinBlock;
	}

	public void setResPinBlock(String resPinBlock) {
		this.resPinBlock = resPinBlock;
	}

	public String getPsn() {
		return psn;
	}

	public void setPsn(String psn) {
		this.psn = psn;
	}

	public String getIndexofAP() {
		return IndexofAP;
	}

	public void setIndexofAP(String indexofAP) {
		IndexofAP = indexofAP;
	}

	public String getZmkKeyName() {
		return zmkKeyName;
	}

	public void setZmkKeyName(String zmkKeyName) {
		this.zmkKeyName = zmkKeyName;
	}

	public String getDataBuf() {
		return dataBuf;
	}

	public void setDataBuf(String dataBuf) {
		this.dataBuf = dataBuf;
	}

}
