package com.tencentcloudapi.cloudapp.v20220530;
public enum CloudappErrorCode {
     /* DBError */
     INTERNALERROR_DBERROR("InternalError.DBError"),
     
     /* 内部错误，操作失败 */
     INTERNALERROR_FAILOPERATOR("InternalError.FailOperator"),
     
     /* 签名失败 */
     INTERNALERROR_FAILTOSIGN("InternalError.FailToSign"),
     
     /* 参数错误，请检查后重试 */
     INVALIDPARAMETERVALUE_INVALIDPARAMS("InvalidParameterValue.InvalidParams"),
     
     /* 没有权限推送用量，请检查参数 */
     OPERATIONDENIED_SENDMEASURESNOTPERM("OperationDenied.SendMeasuresNotPerm"),
     
     /* 请求的次数超过了频率限制。 */
     REQUESTLIMITEXCEEDED("RequestLimitExceeded"),
     
     /* 找不到该License */
     RESOURCENOTFOUND_LICENSENOTFOUNDERR("ResourceNotFound.LicenseNotFoundErr");
     
    private String value;
    private CloudappErrorCode (String value){
        this.value = value;
    }
    /**
     * @return errorcode value
     */
    public String getValue() {
        return value;
    }
}

