package com.tencentcloudapi.makers.v20261113;
public enum MakersErrorCode {
     /* 操作失败。 */
     FAILEDOPERATION("FailedOperation"),
     
     /* FailedOperation.DatabaseCreating */
     FAILEDOPERATION_DATABASECREATING("FailedOperation.DatabaseCreating"),
     
     /* FailedOperation.DatabaseNotReady */
     FAILEDOPERATION_DATABASENOTREADY("FailedOperation.DatabaseNotReady"),
     
     /* Git 授权已过期。 */
     FAILEDOPERATION_GITAUTHEXPIRED("FailedOperation.GitAuthExpired"),
     
     /* FailedOperation.ZoneNotReady */
     FAILEDOPERATION_ZONENOTREADY("FailedOperation.ZoneNotReady"),
     
     /* 内部错误。 */
     INTERNALERROR("InternalError"),
     
     /* 参数错误。 */
     INVALIDPARAMETER("InvalidParameter"),
     
     /* 参数取值不合法，或请求的资源不属于当前账号。 */
     INVALIDPARAMETER_SECURITY("InvalidParameter.Security"),
     
     /* 超过配额限制。 */
     LIMITEXCEEDED("LimitExceeded"),
     
     /* 当前套餐不支持该操作，或已达到套餐配额上限。 */
     LIMITEXCEEDED_QUOTA("LimitExceeded.Quota"),
     
     /* OperationDenied.DatabaseAccessNotApproved */
     OPERATIONDENIED_DATABASEACCESSNOTAPPROVED("OperationDenied.DatabaseAccessNotApproved"),
     
     /* ResourceInUse.Alias */
     RESOURCEINUSE_ALIAS("ResourceInUse.Alias"),
     
     /* ResourceInUse.Binding */
     RESOURCEINUSE_BINDING("ResourceInUse.Binding"),
     
     /* ResourceInUse.DatabaseName */
     RESOURCEINUSE_DATABASENAME("ResourceInUse.DatabaseName"),
     
     /* 资源不存在。 */
     RESOURCENOTFOUND("ResourceNotFound"),
     
     /* 资源不可用。 */
     RESOURCEUNAVAILABLE("ResourceUnavailable"),
     
     /* 未授权操作。 */
     UNAUTHORIZEDOPERATION("UnauthorizedOperation");
     
    private String value;
    private MakersErrorCode (String value){
        this.value = value;
    }
    /**
     * @return errorcode value
     */
    public String getValue() {
        return value;
    }
}

