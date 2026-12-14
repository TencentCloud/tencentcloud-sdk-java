/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.cynosdb.v20190107;

import java.lang.reflect.Type;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.tencentcloudapi.common.exception.TencentCloudSDKException;
import com.tencentcloudapi.common.AbstractClient;
import com.tencentcloudapi.common.profile.ClientProfile;
import com.tencentcloudapi.common.JsonResponseModel;
import com.tencentcloudapi.common.Credential;
import com.tencentcloudapi.cynosdb.v20190107.models.*;

public class CynosdbClient extends AbstractClient{
    private static String endpoint = "cynosdb.tencentcloudapi.com";
    private static String service = "cynosdb";
    private static String version = "2019-01-07";

    public CynosdbClient(Credential credential, String region) {
        this(credential, region, new ClientProfile());
    }

    public CynosdbClient(Credential credential, String region, ClientProfile profile) {
        super(CynosdbClient.endpoint, CynosdbClient.version, credential, region, profile);
    }

    /**
     *本接口（ActivateInstance）用于恢复已隔离的实例访问。
     * @param req ActivateInstanceRequest
     * @return ActivateInstanceResponse
     * @throws TencentCloudSDKException
     */
    public ActivateInstanceResponse ActivateInstance(ActivateInstanceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ActivateInstance", ActivateInstanceResponse.class);
    }

    /**
     *解除分析集群隔离状态
     * @param req ActivateLibraDBClusterRequest
     * @return ActivateLibraDBClusterResponse
     * @throws TencentCloudSDKException
     */
    public ActivateLibraDBClusterResponse ActivateLibraDBCluster(ActivateLibraDBClusterRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ActivateLibraDBCluster", ActivateLibraDBClusterResponse.class);
    }

    /**
     *本接口（ActivateLibraDBInstance）用于解除已隔离的只读分析引擎实例。
     * @param req ActivateLibraDBInstanceRequest
     * @return ActivateLibraDBInstanceResponse
     * @throws TencentCloudSDKException
     */
    public ActivateLibraDBInstanceResponse ActivateLibraDBInstance(ActivateLibraDBInstanceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ActivateLibraDBInstance", ActivateLibraDBInstanceResponse.class);
    }

    /**
     *本接口（AddClusterSlaveZone）用于对集群开启多可用区部署。
     * @param req AddClusterSlaveZoneRequest
     * @return AddClusterSlaveZoneResponse
     * @throws TencentCloudSDKException
     */
    public AddClusterSlaveZoneResponse AddClusterSlaveZone(AddClusterSlaveZoneRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "AddClusterSlaveZone", AddClusterSlaveZoneResponse.class);
    }

    /**
     *本接口（AddInstances）用于集群添加实例。
     * @param req AddInstancesRequest
     * @return AddInstancesResponse
     * @throws TencentCloudSDKException
     */
    public AddInstancesResponse AddInstances(AddInstancesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "AddInstances", AddInstancesResponse.class);
    }

    /**
     *本接口（AddLibraDBInstances）用于集群添加只读分析引擎
     * @param req AddLibraDBInstancesRequest
     * @return AddLibraDBInstancesResponse
     * @throws TencentCloudSDKException
     */
    public AddLibraDBInstancesResponse AddLibraDBInstances(AddLibraDBInstancesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "AddLibraDBInstances", AddLibraDBInstancesResponse.class);
    }

    /**
     *添加serverless集群只读实例
     * @param req AddServerlessRoInstancesRequest
     * @return AddServerlessRoInstancesResponse
     * @throws TencentCloudSDKException
     */
    public AddServerlessRoInstancesResponse AddServerlessRoInstances(AddServerlessRoInstancesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "AddServerlessRoInstances", AddServerlessRoInstancesResponse.class);
    }

    /**
     *本接口（AssociateSecurityGroups）用于安全组批量绑定云资源。
     * @param req AssociateSecurityGroupsRequest
     * @return AssociateSecurityGroupsResponse
     * @throws TencentCloudSDKException
     */
    public AssociateSecurityGroupsResponse AssociateSecurityGroups(AssociateSecurityGroupsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "AssociateSecurityGroups", AssociateSecurityGroupsResponse.class);
    }

    /**
     *本接口（BindClusterResourcePackages）用于为集群绑定资源包。
     * @param req BindClusterResourcePackagesRequest
     * @return BindClusterResourcePackagesResponse
     * @throws TencentCloudSDKException
     */
    public BindClusterResourcePackagesResponse BindClusterResourcePackages(BindClusterResourcePackagesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "BindClusterResourcePackages", BindClusterResourcePackagesResponse.class);
    }

    /**
     *计算修改备份保留时长后将会过期删除的备份文件列表
     * @param req CalculateBackupSaveSecExpiresRequest
     * @return CalculateBackupSaveSecExpiresResponse
     * @throws TencentCloudSDKException
     */
    public CalculateBackupSaveSecExpiresResponse CalculateBackupSaveSecExpires(CalculateBackupSaveSecExpiresRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CalculateBackupSaveSecExpires", CalculateBackupSaveSecExpiresResponse.class);
    }

    /**
     *取消Serverless集群的弹性计划
     * @param req CancelClusterServerlessScalePlanRequest
     * @return CancelClusterServerlessScalePlanResponse
     * @throws TencentCloudSDKException
     */
    public CancelClusterServerlessScalePlanResponse CancelClusterServerlessScalePlan(CancelClusterServerlessScalePlanRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CancelClusterServerlessScalePlan", CancelClusterServerlessScalePlanResponse.class);
    }

    /**
     *取消等待执行的任务
     * @param req CancelTaskRequest
     * @return CancelTaskResponse
     * @throws TencentCloudSDKException
     */
    public CancelTaskResponse CancelTask(CancelTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CancelTask", CancelTaskResponse.class);
    }

    /**
     *本接口（CheckCreateLibraDBInstance）用于校验集群是否可以添加只读分析引擎实例
     * @param req CheckCreateLibraDBInstanceRequest
     * @return CheckCreateLibraDBInstanceResponse
     * @throws TencentCloudSDKException
     */
    public CheckCreateLibraDBInstanceResponse CheckCreateLibraDBInstance(CheckCreateLibraDBInstanceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CheckCreateLibraDBInstance", CheckCreateLibraDBInstanceResponse.class);
    }

    /**
     *本接口（CheckTransferClusterZone）用于检查是否可以发起跨可用区迁移。
     * @param req CheckTransferClusterZoneRequest
     * @return CheckTransferClusterZoneResponse
     * @throws TencentCloudSDKException
     */
    public CheckTransferClusterZoneResponse CheckTransferClusterZone(CheckTransferClusterZoneRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CheckTransferClusterZone", CheckTransferClusterZoneResponse.class);
    }

    /**
     *本接口（CloseAuditService）用于关闭 TDSQL-C MySQL 实例的数据库审计服务。
     * @param req CloseAuditServiceRequest
     * @return CloseAuditServiceResponse
     * @throws TencentCloudSDKException
     */
    public CloseAuditServiceResponse CloseAuditService(CloseAuditServiceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CloseAuditService", CloseAuditServiceResponse.class);
    }

    /**
     *本接口（CloseClusterPasswordComplexity）用于关闭集群密码复杂度。
     * @param req CloseClusterPasswordComplexityRequest
     * @return CloseClusterPasswordComplexityResponse
     * @throws TencentCloudSDKException
     */
    public CloseClusterPasswordComplexityResponse CloseClusterPasswordComplexity(CloseClusterPasswordComplexityRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CloseClusterPasswordComplexity", CloseClusterPasswordComplexityResponse.class);
    }

    /**
     *本接口（CloseProxy）用于关闭集群的数据库代理服务。
     * @param req CloseProxyRequest
     * @return CloseProxyResponse
     * @throws TencentCloudSDKException
     */
    public CloseProxyResponse CloseProxy(CloseProxyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CloseProxy", CloseProxyResponse.class);
    }

    /**
     *本接口（CloseProxyEndPoint）用于关闭数据库代理连接地址。
     * @param req CloseProxyEndPointRequest
     * @return CloseProxyEndPointResponse
     * @throws TencentCloudSDKException
     */
    public CloseProxyEndPointResponse CloseProxyEndPoint(CloseProxyEndPointRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CloseProxyEndPoint", CloseProxyEndPointResponse.class);
    }

    /**
     *关闭SSL加密
     * @param req CloseSSLRequest
     * @return CloseSSLResponse
     * @throws TencentCloudSDKException
     */
    public CloseSSLResponse CloseSSL(CloseSSLRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CloseSSL", CloseSSLResponse.class);
    }

    /**
     *本接口（CloseWan）用于关闭外网。
     * @param req CloseWanRequest
     * @return CloseWanResponse
     * @throws TencentCloudSDKException
     */
    public CloseWanResponse CloseWan(CloseWanRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CloseWan", CloseWanResponse.class);
    }

    /**
     *将备份文件复制到指定的备份保险箱
     * @param req CopyBackupToVaultRequest
     * @return CopyBackupToVaultResponse
     * @throws TencentCloudSDKException
     */
    public CopyBackupToVaultResponse CopyBackupToVault(CopyBackupToVaultRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CopyBackupToVault", CopyBackupToVaultResponse.class);
    }

    /**
     *本接口（CopyClusterPasswordComplexity）用于复制集群密码复杂度。
     * @param req CopyClusterPasswordComplexityRequest
     * @return CopyClusterPasswordComplexityResponse
     * @throws TencentCloudSDKException
     */
    public CopyClusterPasswordComplexityResponse CopyClusterPasswordComplexity(CopyClusterPasswordComplexityRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CopyClusterPasswordComplexity", CopyClusterPasswordComplexityResponse.class);
    }

    /**
     *本接口（CreateAccounts）用于创建用户账号。
     * @param req CreateAccountsRequest
     * @return CreateAccountsResponse
     * @throws TencentCloudSDKException
     */
    public CreateAccountsResponse CreateAccounts(CreateAccountsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateAccounts", CreateAccountsResponse.class);
    }

    /**
     *本接口(CreateAuditLogFile)用于创建云数据库实例的审计日志文件。
     * @param req CreateAuditLogFileRequest
     * @return CreateAuditLogFileResponse
     * @throws TencentCloudSDKException
     */
    public CreateAuditLogFileResponse CreateAuditLogFile(CreateAuditLogFileRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateAuditLogFile", CreateAuditLogFileResponse.class);
    }

    /**
     *本接口（CreateAuditRuleTemplate）用于创建审计规则模板。
     * @param req CreateAuditRuleTemplateRequest
     * @return CreateAuditRuleTemplateResponse
     * @throws TencentCloudSDKException
     */
    public CreateAuditRuleTemplateResponse CreateAuditRuleTemplate(CreateAuditRuleTemplateRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateAuditRuleTemplate", CreateAuditRuleTemplateResponse.class);
    }

    /**
     *本接口（CreateBackup）用于为集群创建手动备份。
     * @param req CreateBackupRequest
     * @return CreateBackupResponse
     * @throws TencentCloudSDKException
     */
    public CreateBackupResponse CreateBackup(CreateBackupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateBackup", CreateBackupResponse.class);
    }

    /**
     *本接口（CreateCLSDelivery）用于创建日志投递。
     * @param req CreateCLSDeliveryRequest
     * @return CreateCLSDeliveryResponse
     * @throws TencentCloudSDKException
     */
    public CreateCLSDeliveryResponse CreateCLSDelivery(CreateCLSDeliveryRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateCLSDelivery", CreateCLSDeliveryResponse.class);
    }

    /**
     *本接口（CreateClusterDatabase）用于创建数据库。
     * @param req CreateClusterDatabaseRequest
     * @return CreateClusterDatabaseResponse
     * @throws TencentCloudSDKException
     */
    public CreateClusterDatabaseResponse CreateClusterDatabase(CreateClusterDatabaseRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateClusterDatabase", CreateClusterDatabaseResponse.class);
    }

    /**
     *创建集群的周期弹性策略
     * @param req CreateClusterPeriodScalePolicyRequest
     * @return CreateClusterPeriodScalePolicyResponse
     * @throws TencentCloudSDKException
     */
    public CreateClusterPeriodScalePolicyResponse CreateClusterPeriodScalePolicy(CreateClusterPeriodScalePolicyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateClusterPeriodScalePolicy", CreateClusterPeriodScalePolicyResponse.class);
    }

    /**
     *本接口（CreateClusters）用于新购集群。
     * @param req CreateClustersRequest
     * @return CreateClustersResponse
     * @throws TencentCloudSDKException
     */
    public CreateClustersResponse CreateClusters(CreateClustersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateClusters", CreateClustersResponse.class);
    }

    /**
     *本接口（CreateClusters）用于新购集群。
     * @param req CreateIntegrateClusterRequest
     * @return CreateIntegrateClusterResponse
     * @throws TencentCloudSDKException
     */
    public CreateIntegrateClusterResponse CreateIntegrateCluster(CreateIntegrateClusterRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateIntegrateCluster", CreateIntegrateClusterResponse.class);
    }

    /**
     *本接口（CreateLibraDBClusterAccounts）用于创建分析集群账号
     * @param req CreateLibraDBClusterAccountsRequest
     * @return CreateLibraDBClusterAccountsResponse
     * @throws TencentCloudSDKException
     */
    public CreateLibraDBClusterAccountsResponse CreateLibraDBClusterAccounts(CreateLibraDBClusterAccountsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateLibraDBClusterAccounts", CreateLibraDBClusterAccountsResponse.class);
    }

    /**
     *创建 TDSQL-C 分析集群
     * @param req CreateLibraDBClustersRequest
     * @return CreateLibraDBClustersResponse
     * @throws TencentCloudSDKException
     */
    public CreateLibraDBClustersResponse CreateLibraDBClusters(CreateLibraDBClustersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateLibraDBClusters", CreateLibraDBClustersResponse.class);
    }

    /**
     *本接口（CreateParamTemplate）用于创建参数模板。
     * @param req CreateParamTemplateRequest
     * @return CreateParamTemplateResponse
     * @throws TencentCloudSDKException
     */
    public CreateParamTemplateResponse CreateParamTemplate(CreateParamTemplateRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateParamTemplate", CreateParamTemplateResponse.class);
    }

    /**
     *本接口（CreateProxy）用于开启集群的数据库代理。
     * @param req CreateProxyRequest
     * @return CreateProxyResponse
     * @throws TencentCloudSDKException
     */
    public CreateProxyResponse CreateProxy(CreateProxyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateProxy", CreateProxyResponse.class);
    }

    /**
     *本接口（CreateProxyEndPoint）用于创建数据库代理连接点。
     * @param req CreateProxyEndPointRequest
     * @return CreateProxyEndPointResponse
     * @throws TencentCloudSDKException
     */
    public CreateProxyEndPointResponse CreateProxyEndPoint(CreateProxyEndPointRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateProxyEndPoint", CreateProxyEndPointResponse.class);
    }

    /**
     *本接口（CreateProxyEndPoints）用于批量创建数据库代理连接点。
     * @param req CreateProxyEndPointsRequest
     * @return CreateProxyEndPointsResponse
     * @throws TencentCloudSDKException
     */
    public CreateProxyEndPointsResponse CreateProxyEndPoints(CreateProxyEndPointsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateProxyEndPoints", CreateProxyEndPointsResponse.class);
    }

    /**
     *本接口（CreateResourcePackage）用于新购资源包。
     * @param req CreateResourcePackageRequest
     * @return CreateResourcePackageResponse
     * @throws TencentCloudSDKException
     */
    public CreateResourcePackageResponse CreateResourcePackage(CreateResourcePackageRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateResourcePackage", CreateResourcePackageResponse.class);
    }

    /**
     *创建备份保险箱
     * @param req CreateVaultRequest
     * @return CreateVaultResponse
     * @throws TencentCloudSDKException
     */
    public CreateVaultResponse CreateVault(CreateVaultRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateVault", CreateVaultResponse.class);
    }

    /**
     *本接口（DeleteAccounts）用于删除用户账号。
     * @param req DeleteAccountsRequest
     * @return DeleteAccountsResponse
     * @throws TencentCloudSDKException
     */
    public DeleteAccountsResponse DeleteAccounts(DeleteAccountsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteAccounts", DeleteAccountsResponse.class);
    }

    /**
     *本接口（DeleteAuditLogFile）用于删除云数据库实例的审计日志文件。
     * @param req DeleteAuditLogFileRequest
     * @return DeleteAuditLogFileResponse
     * @throws TencentCloudSDKException
     */
    public DeleteAuditLogFileResponse DeleteAuditLogFile(DeleteAuditLogFileRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteAuditLogFile", DeleteAuditLogFileResponse.class);
    }

    /**
     *本接口（DeleteAuditRuleTemplates）用于删除审计规则模板。
     * @param req DeleteAuditRuleTemplatesRequest
     * @return DeleteAuditRuleTemplatesResponse
     * @throws TencentCloudSDKException
     */
    public DeleteAuditRuleTemplatesResponse DeleteAuditRuleTemplates(DeleteAuditRuleTemplatesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteAuditRuleTemplates", DeleteAuditRuleTemplatesResponse.class);
    }

    /**
     *本接口（DeleteBackup）用于为集群删除手动备份，无法删除自动备份。
     * @param req DeleteBackupRequest
     * @return DeleteBackupResponse
     * @throws TencentCloudSDKException
     */
    public DeleteBackupResponse DeleteBackup(DeleteBackupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteBackup", DeleteBackupResponse.class);
    }

    /**
     *从备份保险箱中删除指定的备份文件
     * @param req DeleteBackupVaultRequest
     * @return DeleteBackupVaultResponse
     * @throws TencentCloudSDKException
     */
    public DeleteBackupVaultResponse DeleteBackupVault(DeleteBackupVaultRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteBackupVault", DeleteBackupVaultResponse.class);
    }

    /**
     *本接口（DeleteCLSDelivery）用于删除日志投递。
     * @param req DeleteCLSDeliveryRequest
     * @return DeleteCLSDeliveryResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCLSDeliveryResponse DeleteCLSDelivery(DeleteCLSDeliveryRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCLSDelivery", DeleteCLSDeliveryResponse.class);
    }

    /**
     *本接口（DeleteClusterDatabase）用于删除数据库。
     * @param req DeleteClusterDatabaseRequest
     * @return DeleteClusterDatabaseResponse
     * @throws TencentCloudSDKException
     */
    public DeleteClusterDatabaseResponse DeleteClusterDatabase(DeleteClusterDatabaseRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteClusterDatabase", DeleteClusterDatabaseResponse.class);
    }

    /**
     *删除周期弹性策略
     * @param req DeleteClusterPeriodScalePolicyRequest
     * @return DeleteClusterPeriodScalePolicyResponse
     * @throws TencentCloudSDKException
     */
    public DeleteClusterPeriodScalePolicyResponse DeleteClusterPeriodScalePolicy(DeleteClusterPeriodScalePolicyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteClusterPeriodScalePolicy", DeleteClusterPeriodScalePolicyResponse.class);
    }

    /**
     *本接口（DeleteClusterSaveBackup）用于为集群删除遗留备份
     * @param req DeleteClusterSaveBackupRequest
     * @return DeleteClusterSaveBackupResponse
     * @throws TencentCloudSDKException
     */
    public DeleteClusterSaveBackupResponse DeleteClusterSaveBackup(DeleteClusterSaveBackupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteClusterSaveBackup", DeleteClusterSaveBackupResponse.class);
    }

    /**
     *删除 TDSQL-C 分析集群
     * @param req DeleteLibraDBClusterRequest
     * @return DeleteLibraDBClusterResponse
     * @throws TencentCloudSDKException
     */
    public DeleteLibraDBClusterResponse DeleteLibraDBCluster(DeleteLibraDBClusterRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteLibraDBCluster", DeleteLibraDBClusterResponse.class);
    }

    /**
     *本接口（DeleteLibraDBClusterAccounts）用于删除分析集群账号
     * @param req DeleteLibraDBClusterAccountsRequest
     * @return DeleteLibraDBClusterAccountsResponse
     * @throws TencentCloudSDKException
     */
    public DeleteLibraDBClusterAccountsResponse DeleteLibraDBClusterAccounts(DeleteLibraDBClusterAccountsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteLibraDBClusterAccounts", DeleteLibraDBClusterAccountsResponse.class);
    }

    /**
     *本接口（DeleteParamTemplate）用于删除用户创建的参数模板。
     * @param req DeleteParamTemplateRequest
     * @return DeleteParamTemplateResponse
     * @throws TencentCloudSDKException
     */
    public DeleteParamTemplateResponse DeleteParamTemplate(DeleteParamTemplateRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteParamTemplate", DeleteParamTemplateResponse.class);
    }

    /**
     *批量删除备份保险箱
     * @param req DeleteVaultsRequest
     * @return DeleteVaultsResponse
     * @throws TencentCloudSDKException
     */
    public DeleteVaultsResponse DeleteVaults(DeleteVaultsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteVaults", DeleteVaultsResponse.class);
    }

    /**
     *本接口（DescribeAccountAllGrantPrivileges）用于查询账号所有可授予的权限。
     * @param req DescribeAccountAllGrantPrivilegesRequest
     * @return DescribeAccountAllGrantPrivilegesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAccountAllGrantPrivilegesResponse DescribeAccountAllGrantPrivileges(DescribeAccountAllGrantPrivilegesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAccountAllGrantPrivileges", DescribeAccountAllGrantPrivilegesResponse.class);
    }

    /**
     *本接口（DescribeAccountPrivileges）用于查询账号已有权限。
     * @param req DescribeAccountPrivilegesRequest
     * @return DescribeAccountPrivilegesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAccountPrivilegesResponse DescribeAccountPrivileges(DescribeAccountPrivilegesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAccountPrivileges", DescribeAccountPrivilegesResponse.class);
    }

    /**
     *本接口（DescribeAccounts）用于查询数据库账号列表。
     * @param req DescribeAccountsRequest
     * @return DescribeAccountsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAccountsResponse DescribeAccounts(DescribeAccountsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAccounts", DescribeAccountsResponse.class);
    }

    /**
     *本接口（DescribeAuditInstanceList）用于获取数据库审计的实例列表。
     * @param req DescribeAuditInstanceListRequest
     * @return DescribeAuditInstanceListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAuditInstanceListResponse DescribeAuditInstanceList(DescribeAuditInstanceListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAuditInstanceList", DescribeAuditInstanceListResponse.class);
    }

    /**
     *本接口(DescribeAuditLogFiles)用于查询云数据库实例的审计日志文件。
     * @param req DescribeAuditLogFilesRequest
     * @return DescribeAuditLogFilesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAuditLogFilesResponse DescribeAuditLogFiles(DescribeAuditLogFilesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAuditLogFiles", DescribeAuditLogFilesResponse.class);
    }

    /**
     *本接口（DescribeAuditLogs）用于查询数据库审计日志。
     * @param req DescribeAuditLogsRequest
     * @return DescribeAuditLogsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAuditLogsResponse DescribeAuditLogs(DescribeAuditLogsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAuditLogs", DescribeAuditLogsResponse.class);
    }

    /**
     *本接口（DescribeAuditRuleTemplates）用于查询审计规则模板信息。
     * @param req DescribeAuditRuleTemplatesRequest
     * @return DescribeAuditRuleTemplatesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAuditRuleTemplatesResponse DescribeAuditRuleTemplates(DescribeAuditRuleTemplatesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAuditRuleTemplates", DescribeAuditRuleTemplatesResponse.class);
    }

    /**
     *本接口（DescribeAuditRuleWithInstanceIds）用于获取实例的审计规则。
     * @param req DescribeAuditRuleWithInstanceIdsRequest
     * @return DescribeAuditRuleWithInstanceIdsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAuditRuleWithInstanceIdsResponse DescribeAuditRuleWithInstanceIds(DescribeAuditRuleWithInstanceIdsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAuditRuleWithInstanceIds", DescribeAuditRuleWithInstanceIdsResponse.class);
    }

    /**
     *本接口（DescribeBackupConfig）用于获取指定集群的备份配置信息，包括全量备份时间段、备份文件保留时间。
     * @param req DescribeBackupConfigRequest
     * @return DescribeBackupConfigResponse
     * @throws TencentCloudSDKException
     */
    public DescribeBackupConfigResponse DescribeBackupConfig(DescribeBackupConfigRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeBackupConfig", DescribeBackupConfigResponse.class);
    }

    /**
     *该接口用户查询当前地域用户设置的默认备份下载来源限制
     * @param req DescribeBackupDownloadRestrictionRequest
     * @return DescribeBackupDownloadRestrictionResponse
     * @throws TencentCloudSDKException
     */
    public DescribeBackupDownloadRestrictionResponse DescribeBackupDownloadRestriction(DescribeBackupDownloadRestrictionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeBackupDownloadRestriction", DescribeBackupDownloadRestrictionResponse.class);
    }

    /**
     *本接口（DescribeBackupDownloadUrl）用于查询集群备份文件下载地址。
     * @param req DescribeBackupDownloadUrlRequest
     * @return DescribeBackupDownloadUrlResponse
     * @throws TencentCloudSDKException
     */
    public DescribeBackupDownloadUrlResponse DescribeBackupDownloadUrl(DescribeBackupDownloadUrlRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeBackupDownloadUrl", DescribeBackupDownloadUrlResponse.class);
    }

    /**
     *该接口用户查询当前地域用户级别设置的默认备份下载来源限制
     * @param req DescribeBackupDownloadUserRestrictionRequest
     * @return DescribeBackupDownloadUserRestrictionResponse
     * @throws TencentCloudSDKException
     */
    public DescribeBackupDownloadUserRestrictionResponse DescribeBackupDownloadUserRestriction(DescribeBackupDownloadUserRestrictionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeBackupDownloadUserRestriction", DescribeBackupDownloadUserRestrictionResponse.class);
    }

    /**
     *本接口（DescribeBackupList）用于查询集群的备份文件列表。
     * @param req DescribeBackupListRequest
     * @return DescribeBackupListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeBackupListResponse DescribeBackupList(DescribeBackupListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeBackupList", DescribeBackupListResponse.class);
    }

    /**
     *根据保险箱ID查询备份文件列表
     * @param req DescribeBackupListByVaultRequest
     * @return DescribeBackupListByVaultResponse
     * @throws TencentCloudSDKException
     */
    public DescribeBackupListByVaultResponse DescribeBackupListByVault(DescribeBackupListByVaultRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeBackupListByVault", DescribeBackupListByVaultResponse.class);
    }

    /**
     *本接口（DescribeBackupOverview）用于查询备份用量总览。
     * @param req DescribeBackupOverviewRequest
     * @return DescribeBackupOverviewResponse
     * @throws TencentCloudSDKException
     */
    public DescribeBackupOverviewResponse DescribeBackupOverview(DescribeBackupOverviewRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeBackupOverview", DescribeBackupOverviewResponse.class);
    }

    /**
     *该接口（DescribeBinlogConfig）用于查询binlog配置
     * @param req DescribeBinlogConfigRequest
     * @return DescribeBinlogConfigResponse
     * @throws TencentCloudSDKException
     */
    public DescribeBinlogConfigResponse DescribeBinlogConfig(DescribeBinlogConfigRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeBinlogConfig", DescribeBinlogConfigResponse.class);
    }

    /**
     *本接口（DescribeBinlogDownloadUrl）用于查询 Binlog 的下载地址。
     * @param req DescribeBinlogDownloadUrlRequest
     * @return DescribeBinlogDownloadUrlResponse
     * @throws TencentCloudSDKException
     */
    public DescribeBinlogDownloadUrlResponse DescribeBinlogDownloadUrl(DescribeBinlogDownloadUrlRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeBinlogDownloadUrl", DescribeBinlogDownloadUrlResponse.class);
    }

    /**
     *查询保险箱内binlog备份
     * @param req DescribeBinlogListByVaultRequest
     * @return DescribeBinlogListByVaultResponse
     * @throws TencentCloudSDKException
     */
    public DescribeBinlogListByVaultResponse DescribeBinlogListByVault(DescribeBinlogListByVaultRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeBinlogListByVault", DescribeBinlogListByVaultResponse.class);
    }

    /**
     *此接口（DescribeBinlogSaveDays）用于查询集群的Binlog保留天数。
     * @param req DescribeBinlogSaveDaysRequest
     * @return DescribeBinlogSaveDaysResponse
     * @throws TencentCloudSDKException
     */
    public DescribeBinlogSaveDaysResponse DescribeBinlogSaveDays(DescribeBinlogSaveDaysRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeBinlogSaveDays", DescribeBinlogSaveDaysResponse.class);
    }

    /**
     *本接口（DescribeBinlogs）用来查询集群 Binlog 日志列表。
     * @param req DescribeBinlogsRequest
     * @return DescribeBinlogsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeBinlogsResponse DescribeBinlogs(DescribeBinlogsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeBinlogs", DescribeBinlogsResponse.class);
    }

    /**
     *本接口（DescribeChangedParamsAfterUpgrade）用于查询升降配运行参数对比。
     * @param req DescribeChangedParamsAfterUpgradeRequest
     * @return DescribeChangedParamsAfterUpgradeResponse
     * @throws TencentCloudSDKException
     */
    public DescribeChangedParamsAfterUpgradeResponse DescribeChangedParamsAfterUpgrade(DescribeChangedParamsAfterUpgradeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeChangedParamsAfterUpgrade", DescribeChangedParamsAfterUpgradeResponse.class);
    }

    /**
     *获取table列表
     * @param req DescribeClusterDatabaseTablesRequest
     * @return DescribeClusterDatabaseTablesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeClusterDatabaseTablesResponse DescribeClusterDatabaseTables(DescribeClusterDatabaseTablesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeClusterDatabaseTables", DescribeClusterDatabaseTablesResponse.class);
    }

    /**
     *本接口（DescribeClusterDatabases）用于获取集群数据库列表。
     * @param req DescribeClusterDatabasesRequest
     * @return DescribeClusterDatabasesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeClusterDatabasesResponse DescribeClusterDatabases(DescribeClusterDatabasesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeClusterDatabases", DescribeClusterDatabasesResponse.class);
    }

    /**
     *该接口（DescribeClusterDetail）用于显示集群详情。
     * @param req DescribeClusterDetailRequest
     * @return DescribeClusterDetailResponse
     * @throws TencentCloudSDKException
     */
    public DescribeClusterDetailResponse DescribeClusterDetail(DescribeClusterDetailRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeClusterDetail", DescribeClusterDetailResponse.class);
    }

    /**
     *本接口（DescribeClusterDetailDatabases）用于查询数据库列表。
     * @param req DescribeClusterDetailDatabasesRequest
     * @return DescribeClusterDetailDatabasesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeClusterDetailDatabasesResponse DescribeClusterDetailDatabases(DescribeClusterDetailDatabasesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeClusterDetailDatabases", DescribeClusterDetailDatabasesResponse.class);
    }

    /**
     *本接口（DescribeClusterInstanceGrps）用于查询实例组信息。
     * @param req DescribeClusterInstanceGroupsRequest
     * @return DescribeClusterInstanceGroupsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeClusterInstanceGroupsResponse DescribeClusterInstanceGroups(DescribeClusterInstanceGroupsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeClusterInstanceGroups", DescribeClusterInstanceGroupsResponse.class);
    }

    /**
     *本接口（DescribeClusterInstanceGrps）用于查询实例组信息。 该接口已废弃，推荐使用DescribeClusterInstanceGroups
     * @param req DescribeClusterInstanceGrpsRequest
     * @return DescribeClusterInstanceGrpsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeClusterInstanceGrpsResponse DescribeClusterInstanceGrps(DescribeClusterInstanceGrpsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeClusterInstanceGrps", DescribeClusterInstanceGrpsResponse.class);
    }

    /**
     *查询可支持的集群类型列表
     * @param req DescribeClusterLevelsRequest
     * @return DescribeClusterLevelsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeClusterLevelsResponse DescribeClusterLevels(DescribeClusterLevelsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeClusterLevels", DescribeClusterLevelsResponse.class);
    }

    /**
     *本接口（DescribeClusterParamLogs）用于查询参数修改记录。
     * @param req DescribeClusterParamLogsRequest
     * @return DescribeClusterParamLogsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeClusterParamLogsResponse DescribeClusterParamLogs(DescribeClusterParamLogsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeClusterParamLogs", DescribeClusterParamLogsResponse.class);
    }

    /**
     *本接口（DescribeClusterParams）用于查询集群参数。
     * @param req DescribeClusterParamsRequest
     * @return DescribeClusterParamsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeClusterParamsResponse DescribeClusterParams(DescribeClusterParamsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeClusterParams", DescribeClusterParamsResponse.class);
    }

    /**
     *本接口（DescribeClusterPasswordComplexity）用于查看集群密码复杂度详情。
     * @param req DescribeClusterPasswordComplexityRequest
     * @return DescribeClusterPasswordComplexityResponse
     * @throws TencentCloudSDKException
     */
    public DescribeClusterPasswordComplexityResponse DescribeClusterPasswordComplexity(DescribeClusterPasswordComplexityRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeClusterPasswordComplexity", DescribeClusterPasswordComplexityResponse.class);
    }

    /**
     *查询集群内所有的周期弹性策略
     * @param req DescribeClusterPeriodScalePolicyRequest
     * @return DescribeClusterPeriodScalePolicyResponse
     * @throws TencentCloudSDKException
     */
    public DescribeClusterPeriodScalePolicyResponse DescribeClusterPeriodScalePolicy(DescribeClusterPeriodScalePolicyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeClusterPeriodScalePolicy", DescribeClusterPeriodScalePolicyResponse.class);
    }

    /**
     *本接口（DescribeClusterReadOnly）用于查询集群只读开关。
     * @param req DescribeClusterReadOnlyRequest
     * @return DescribeClusterReadOnlyResponse
     * @throws TencentCloudSDKException
     */
    public DescribeClusterReadOnlyResponse DescribeClusterReadOnly(DescribeClusterReadOnlyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeClusterReadOnly", DescribeClusterReadOnlyResponse.class);
    }

    /**
     *查询Serverless弹性扩容计划
     * @param req DescribeClusterServerlessScalePlansRequest
     * @return DescribeClusterServerlessScalePlansResponse
     * @throws TencentCloudSDKException
     */
    public DescribeClusterServerlessScalePlansResponse DescribeClusterServerlessScalePlans(DescribeClusterServerlessScalePlansRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeClusterServerlessScalePlans", DescribeClusterServerlessScalePlansResponse.class);
    }

    /**
     *本接口（DescribeClusterStorageAutoExpand）用于查询自动库容配置。
     * @param req DescribeClusterStorageAutoExpandRequest
     * @return DescribeClusterStorageAutoExpandResponse
     * @throws TencentCloudSDKException
     */
    public DescribeClusterStorageAutoExpandResponse DescribeClusterStorageAutoExpand(DescribeClusterStorageAutoExpandRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeClusterStorageAutoExpand", DescribeClusterStorageAutoExpandResponse.class);
    }

    /**
     *查询集群透明加密信息
     * @param req DescribeClusterTransparentEncryptInfoRequest
     * @return DescribeClusterTransparentEncryptInfoResponse
     * @throws TencentCloudSDKException
     */
    public DescribeClusterTransparentEncryptInfoResponse DescribeClusterTransparentEncryptInfo(DescribeClusterTransparentEncryptInfoRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeClusterTransparentEncryptInfo", DescribeClusterTransparentEncryptInfoResponse.class);
    }

    /**
     *本接口（DescribeClusters）用于查询集群列表。
     * @param req DescribeClustersRequest
     * @return DescribeClustersResponse
     * @throws TencentCloudSDKException
     */
    public DescribeClustersResponse DescribeClusters(DescribeClustersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeClusters", DescribeClustersResponse.class);
    }

    /**
     *本接口（DescribeDBSecurityGroups）用于查询实例安全组信息。
     * @param req DescribeDBSecurityGroupsRequest
     * @return DescribeDBSecurityGroupsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeDBSecurityGroupsResponse DescribeDBSecurityGroups(DescribeDBSecurityGroupsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeDBSecurityGroups", DescribeDBSecurityGroupsResponse.class);
    }

    /**
     *本接口（DescribeFlow）用于查询任务流信息。
     * @param req DescribeFlowRequest
     * @return DescribeFlowResponse
     * @throws TencentCloudSDKException
     */
    public DescribeFlowResponse DescribeFlow(DescribeFlowRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeFlow", DescribeFlowResponse.class);
    }

    /**
     *本接口（DescribeInstanceCLSLogDelivery）用于查询实例日志投递信息。
     * @param req DescribeInstanceCLSLogDeliveryRequest
     * @return DescribeInstanceCLSLogDeliveryResponse
     * @throws TencentCloudSDKException
     */
    public DescribeInstanceCLSLogDeliveryResponse DescribeInstanceCLSLogDelivery(DescribeInstanceCLSLogDeliveryRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeInstanceCLSLogDelivery", DescribeInstanceCLSLogDeliveryResponse.class);
    }

    /**
     *本接口(DescribeInstanceDetail)用于查询实例详情。
     * @param req DescribeInstanceDetailRequest
     * @return DescribeInstanceDetailResponse
     * @throws TencentCloudSDKException
     */
    public DescribeInstanceDetailResponse DescribeInstanceDetail(DescribeInstanceDetailRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeInstanceDetail", DescribeInstanceDetailResponse.class);
    }

    /**
     *本接口（DescribeInstanceErrorLogs）用于查询实例错误日志列表。
     * @param req DescribeInstanceErrorLogsRequest
     * @return DescribeInstanceErrorLogsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeInstanceErrorLogsResponse DescribeInstanceErrorLogs(DescribeInstanceErrorLogsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeInstanceErrorLogs", DescribeInstanceErrorLogsResponse.class);
    }

    /**
     *本接口（DescribeInstanceParams）用于查询实例参数列表。
     * @param req DescribeInstanceParamsRequest
     * @return DescribeInstanceParamsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeInstanceParamsResponse DescribeInstanceParams(DescribeInstanceParamsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeInstanceParams", DescribeInstanceParamsResponse.class);
    }

    /**
     *查询集群设置的serverless弹性配置
     * @param req DescribeInstanceServerlessQuotaRequest
     * @return DescribeInstanceServerlessQuotaResponse
     * @throws TencentCloudSDKException
     */
    public DescribeInstanceServerlessQuotaResponse DescribeInstanceServerlessQuota(DescribeInstanceServerlessQuotaRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeInstanceServerlessQuota", DescribeInstanceServerlessQuotaResponse.class);
    }

    /**
     *此接口（DescribeInstanceSlowQueries）用于查询实例慢日志详情。受到平台返回大小限制，当返回结果过大时，可能会对超过限制的内容进行截断。
     * @param req DescribeInstanceSlowQueriesRequest
     * @return DescribeInstanceSlowQueriesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeInstanceSlowQueriesResponse DescribeInstanceSlowQueries(DescribeInstanceSlowQueriesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeInstanceSlowQueries", DescribeInstanceSlowQueriesResponse.class);
    }

    /**
     *本接口（DescribeInstanceSpecs）用于查询购买页可购买的实例规格。
     * @param req DescribeInstanceSpecsRequest
     * @return DescribeInstanceSpecsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeInstanceSpecsResponse DescribeInstanceSpecs(DescribeInstanceSpecsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeInstanceSpecs", DescribeInstanceSpecsResponse.class);
    }

    /**
     *根据操作类型查询实例规格
     * @param req DescribeInstanceSpecsByOperationTypeRequest
     * @return DescribeInstanceSpecsByOperationTypeResponse
     * @throws TencentCloudSDKException
     */
    public DescribeInstanceSpecsByOperationTypeResponse DescribeInstanceSpecsByOperationType(DescribeInstanceSpecsByOperationTypeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeInstanceSpecsByOperationType", DescribeInstanceSpecsByOperationTypeResponse.class);
    }

    /**
     *本接口(DescribeInstances)用于查询实例列表。
     * @param req DescribeInstancesRequest
     * @return DescribeInstancesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeInstancesResponse DescribeInstances(DescribeInstancesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeInstances", DescribeInstancesResponse.class);
    }

    /**
     *本接口（DescribeInstancesWithinSameCluster）用于查询同一集群下实例列表
     * @param req DescribeInstancesWithinSameClusterRequest
     * @return DescribeInstancesWithinSameClusterResponse
     * @throws TencentCloudSDKException
     */
    public DescribeInstancesWithinSameClusterResponse DescribeInstancesWithinSameCluster(DescribeInstancesWithinSameClusterRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeInstancesWithinSameCluster", DescribeInstancesWithinSameClusterResponse.class);
    }

    /**
     *本接口（DescribeIntegrateTask）用于查询集群任务。
     * @param req DescribeIntegrateTaskRequest
     * @return DescribeIntegrateTaskResponse
     * @throws TencentCloudSDKException
     */
    public DescribeIntegrateTaskResponse DescribeIntegrateTask(DescribeIntegrateTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeIntegrateTask", DescribeIntegrateTaskResponse.class);
    }

    /**
     *本接口（DescribeIsolatedInstances）用于查询回收站实例列表。
     * @param req DescribeIsolatedInstancesRequest
     * @return DescribeIsolatedInstancesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeIsolatedInstancesResponse DescribeIsolatedInstances(DescribeIsolatedInstancesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeIsolatedInstances", DescribeIsolatedInstancesResponse.class);
    }

    /**
     *本接口（DescribeLibraDBClusterAccountAllPrivileges）用于查询分析集群账号全部权限
     * @param req DescribeLibraDBClusterAccountAllPrivilegesRequest
     * @return DescribeLibraDBClusterAccountAllPrivilegesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeLibraDBClusterAccountAllPrivilegesResponse DescribeLibraDBClusterAccountAllPrivileges(DescribeLibraDBClusterAccountAllPrivilegesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeLibraDBClusterAccountAllPrivileges", DescribeLibraDBClusterAccountAllPrivilegesResponse.class);
    }

    /**
     *本接口（DescribeLibraDBClusterAccountPrivileges）用于查询分析集群账号权限
     * @param req DescribeLibraDBClusterAccountPrivilegesRequest
     * @return DescribeLibraDBClusterAccountPrivilegesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeLibraDBClusterAccountPrivilegesResponse DescribeLibraDBClusterAccountPrivileges(DescribeLibraDBClusterAccountPrivilegesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeLibraDBClusterAccountPrivileges", DescribeLibraDBClusterAccountPrivilegesResponse.class);
    }

    /**
     *本接口（DescribeLibraDBClusterAccounts）用于查询分析集群账号
     * @param req DescribeLibraDBClusterAccountsRequest
     * @return DescribeLibraDBClusterAccountsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeLibraDBClusterAccountsResponse DescribeLibraDBClusterAccounts(DescribeLibraDBClusterAccountsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeLibraDBClusterAccounts", DescribeLibraDBClusterAccountsResponse.class);
    }

    /**
     *本接口（DescribeLibraDBClusterAutoMapRule）用于查看分析集群高级映射规则
     * @param req DescribeLibraDBClusterAutoMapRuleRequest
     * @return DescribeLibraDBClusterAutoMapRuleResponse
     * @throws TencentCloudSDKException
     */
    public DescribeLibraDBClusterAutoMapRuleResponse DescribeLibraDBClusterAutoMapRule(DescribeLibraDBClusterAutoMapRuleRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeLibraDBClusterAutoMapRule", DescribeLibraDBClusterAutoMapRuleResponse.class);
    }

    /**
     *查询 TDSQL-C 分析集群信息
     * @param req DescribeLibraDBClusterDetailRequest
     * @return DescribeLibraDBClusterDetailResponse
     * @throws TencentCloudSDKException
     */
    public DescribeLibraDBClusterDetailResponse DescribeLibraDBClusterDetail(DescribeLibraDBClusterDetailRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeLibraDBClusterDetail", DescribeLibraDBClusterDetailResponse.class);
    }

    /**
     *本接口（ModifyLibraDBForwardConfig）用于查看分析集群库表映射关系
     * @param req DescribeLibraDBClusterTableMappingRequest
     * @return DescribeLibraDBClusterTableMappingResponse
     * @throws TencentCloudSDKException
     */
    public DescribeLibraDBClusterTableMappingResponse DescribeLibraDBClusterTableMapping(DescribeLibraDBClusterTableMappingRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeLibraDBClusterTableMapping", DescribeLibraDBClusterTableMappingResponse.class);
    }

    /**
     *查询分析集群列表
     * @param req DescribeLibraDBClustersRequest
     * @return DescribeLibraDBClustersResponse
     * @throws TencentCloudSDKException
     */
    public DescribeLibraDBClustersResponse DescribeLibraDBClusters(DescribeLibraDBClustersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeLibraDBClusters", DescribeLibraDBClustersResponse.class);
    }

    /**
     *本接口（DescribeLibraDBDataSource）用于查询分析集群的源实例信息
     * @param req DescribeLibraDBDataSourceRequest
     * @return DescribeLibraDBDataSourceResponse
     * @throws TencentCloudSDKException
     */
    public DescribeLibraDBDataSourceResponse DescribeLibraDBDataSource(DescribeLibraDBDataSourceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeLibraDBDataSource", DescribeLibraDBDataSourceResponse.class);
    }

    /**
     *本接口（DescribeLibraDBForwardConfig）用于查询分析引擎转发参数
     * @param req DescribeLibraDBForwardConfigRequest
     * @return DescribeLibraDBForwardConfigResponse
     * @throws TencentCloudSDKException
     */
    public DescribeLibraDBForwardConfigResponse DescribeLibraDBForwardConfig(DescribeLibraDBForwardConfigRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeLibraDBForwardConfig", DescribeLibraDBForwardConfigResponse.class);
    }

    /**
     *本接口(DescribeLibraDBInstanceDetail)用于查询只读分析引擎详情
     * @param req DescribeLibraDBInstanceDetailRequest
     * @return DescribeLibraDBInstanceDetailResponse
     * @throws TencentCloudSDKException
     */
    public DescribeLibraDBInstanceDetailResponse DescribeLibraDBInstanceDetail(DescribeLibraDBInstanceDetailRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeLibraDBInstanceDetail", DescribeLibraDBInstanceDetailResponse.class);
    }

    /**
     *本接口(DescribeLibraDBInstanceSpecs)用于查询只读分析引擎在该地域支持的规格列表信息
     * @param req DescribeLibraDBInstanceSpecsRequest
     * @return DescribeLibraDBInstanceSpecsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeLibraDBInstanceSpecsResponse DescribeLibraDBInstanceSpecs(DescribeLibraDBInstanceSpecsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeLibraDBInstanceSpecs", DescribeLibraDBInstanceSpecsResponse.class);
    }

    /**
     *本接口（DescribeLibraDBSlowLogs）为只读分析引擎的慢 SQL 明细查询接口
     * @param req DescribeLibraDBSlowLogsRequest
     * @return DescribeLibraDBSlowLogsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeLibraDBSlowLogsResponse DescribeLibraDBSlowLogs(DescribeLibraDBSlowLogsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeLibraDBSlowLogs", DescribeLibraDBSlowLogsResponse.class);
    }

    /**
     *查询只读分析引擎支持的版本列表
     * @param req DescribeLibraDBVersionRequest
     * @return DescribeLibraDBVersionResponse
     * @throws TencentCloudSDKException
     */
    public DescribeLibraDBVersionResponse DescribeLibraDBVersion(DescribeLibraDBVersionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeLibraDBVersion", DescribeLibraDBVersionResponse.class);
    }

    /**
     *本接口（DescribeMaintainPeriod）用于查询实例维护时间窗。
     * @param req DescribeMaintainPeriodRequest
     * @return DescribeMaintainPeriodResponse
     * @throws TencentCloudSDKException
     */
    public DescribeMaintainPeriodResponse DescribeMaintainPeriod(DescribeMaintainPeriodRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeMaintainPeriod", DescribeMaintainPeriodResponse.class);
    }

    /**
     *本接口（DescribeParamTemplateDetail）用于查询用户参数模板详情。
     * @param req DescribeParamTemplateDetailRequest
     * @return DescribeParamTemplateDetailResponse
     * @throws TencentCloudSDKException
     */
    public DescribeParamTemplateDetailResponse DescribeParamTemplateDetail(DescribeParamTemplateDetailRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeParamTemplateDetail", DescribeParamTemplateDetailResponse.class);
    }

    /**
     *本接口（DescribeParamTemplates）用于查询用户指定产品下的所有参数模板信息。
     * @param req DescribeParamTemplatesRequest
     * @return DescribeParamTemplatesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeParamTemplatesResponse DescribeParamTemplates(DescribeParamTemplatesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeParamTemplates", DescribeParamTemplatesResponse.class);
    }

    /**
     *本接口（DescribeProjectSecurityGroups）用于查询项目安全组信息。
     * @param req DescribeProjectSecurityGroupsRequest
     * @return DescribeProjectSecurityGroupsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeProjectSecurityGroupsResponse DescribeProjectSecurityGroups(DescribeProjectSecurityGroupsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeProjectSecurityGroups", DescribeProjectSecurityGroupsResponse.class);
    }

    /**
     *本接口（DescribeProxies）用于查询数据库代理列表。
     * @param req DescribeProxiesRequest
     * @return DescribeProxiesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeProxiesResponse DescribeProxies(DescribeProxiesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeProxies", DescribeProxiesResponse.class);
    }

    /**
     *本接口（DescribeProxyNodes）用于查询代理节点列表。
     * @param req DescribeProxyNodesRequest
     * @return DescribeProxyNodesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeProxyNodesResponse DescribeProxyNodes(DescribeProxyNodesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeProxyNodes", DescribeProxyNodesResponse.class);
    }

    /**
     *本接口（DescribeProxySpecs）用于查询数据库代理规格。
     * @param req DescribeProxySpecsRequest
     * @return DescribeProxySpecsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeProxySpecsResponse DescribeProxySpecs(DescribeProxySpecsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeProxySpecs", DescribeProxySpecsResponse.class);
    }

    /**
     *该接口(DescribeProxyZoneStocks)查询数据库代理地域库存
     * @param req DescribeProxyZoneStocksRequest
     * @return DescribeProxyZoneStocksResponse
     * @throws TencentCloudSDKException
     */
    public DescribeProxyZoneStocksResponse DescribeProxyZoneStocks(DescribeProxyZoneStocksRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeProxyZoneStocks", DescribeProxyZoneStocksResponse.class);
    }

    /**
     *查询RedoLog备份
     * @param req DescribeRedoLogListByVaultRequest
     * @return DescribeRedoLogListByVaultResponse
     * @throws TencentCloudSDKException
     */
    public DescribeRedoLogListByVaultResponse DescribeRedoLogListByVault(DescribeRedoLogListByVaultRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeRedoLogListByVault", DescribeRedoLogListByVaultResponse.class);
    }

    /**
     *本接口（DescribeRedoLogs）用于查询redo日志列表。
     * @param req DescribeRedoLogsRequest
     * @return DescribeRedoLogsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeRedoLogsResponse DescribeRedoLogs(DescribeRedoLogsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeRedoLogs", DescribeRedoLogsResponse.class);
    }

    /**
     *本接口（DescribeResourcePackageDetail）用于查询资源包使用详情。
     * @param req DescribeResourcePackageDetailRequest
     * @return DescribeResourcePackageDetailResponse
     * @throws TencentCloudSDKException
     */
    public DescribeResourcePackageDetailResponse DescribeResourcePackageDetail(DescribeResourcePackageDetailRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeResourcePackageDetail", DescribeResourcePackageDetailResponse.class);
    }

    /**
     *本接口（DescribeResourcePackageList）用于查询资源包列表。
     * @param req DescribeResourcePackageListRequest
     * @return DescribeResourcePackageListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeResourcePackageListResponse DescribeResourcePackageList(DescribeResourcePackageListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeResourcePackageList", DescribeResourcePackageListResponse.class);
    }

    /**
     *本接口（DescribeResourcePackageSaleSpec）用于查询资源包规格。
     * @param req DescribeResourcePackageSaleSpecRequest
     * @return DescribeResourcePackageSaleSpecResponse
     * @throws TencentCloudSDKException
     */
    public DescribeResourcePackageSaleSpecResponse DescribeResourcePackageSaleSpec(DescribeResourcePackageSaleSpecRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeResourcePackageSaleSpec", DescribeResourcePackageSaleSpecResponse.class);
    }

    /**
     *本接口（DescribeResourcesByDealName）用于查询订单关联实例。
     * @param req DescribeResourcesByDealNameRequest
     * @return DescribeResourcesByDealNameResponse
     * @throws TencentCloudSDKException
     */
    public DescribeResourcesByDealNameResponse DescribeResourcesByDealName(DescribeResourcesByDealNameRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeResourcesByDealName", DescribeResourcesByDealNameResponse.class);
    }

    /**
     *本接口（DescribeRollbackTimeRange）用于查询回档时间范围。
     * @param req DescribeRollbackTimeRangeRequest
     * @return DescribeRollbackTimeRangeResponse
     * @throws TencentCloudSDKException
     */
    public DescribeRollbackTimeRangeResponse DescribeRollbackTimeRange(DescribeRollbackTimeRangeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeRollbackTimeRange", DescribeRollbackTimeRangeResponse.class);
    }

    /**
     *本接口(DescribeSQLExecutionPlan)用于查询执行计划详情
     * @param req DescribeSQLExecutionPlanRequest
     * @return DescribeSQLExecutionPlanResponse
     * @throws TencentCloudSDKException
     */
    public DescribeSQLExecutionPlanResponse DescribeSQLExecutionPlan(DescribeSQLExecutionPlanRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeSQLExecutionPlan", DescribeSQLExecutionPlanResponse.class);
    }

    /**
     *查询实例SSL状态
     * @param req DescribeSSLStatusRequest
     * @return DescribeSSLStatusResponse
     * @throws TencentCloudSDKException
     */
    public DescribeSSLStatusResponse DescribeSSLStatus(DescribeSSLStatusRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeSSLStatus", DescribeSSLStatusResponse.class);
    }

    /**
     *本接口（DescribeSaveBackupClusters）用于查询遗留备份集群信息。
     * @param req DescribeSaveBackupClustersRequest
     * @return DescribeSaveBackupClustersResponse
     * @throws TencentCloudSDKException
     */
    public DescribeSaveBackupClustersResponse DescribeSaveBackupClusters(DescribeSaveBackupClustersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeSaveBackupClusters", DescribeSaveBackupClustersResponse.class);
    }

    /**
     *查询Serverless实例可选规格
     * @param req DescribeServerlessInstanceSpecsRequest
     * @return DescribeServerlessInstanceSpecsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeServerlessInstanceSpecsResponse DescribeServerlessInstanceSpecs(DescribeServerlessInstanceSpecsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeServerlessInstanceSpecs", DescribeServerlessInstanceSpecsResponse.class);
    }

    /**
     *查询serverless策略
     * @param req DescribeServerlessStrategyRequest
     * @return DescribeServerlessStrategyResponse
     * @throws TencentCloudSDKException
     */
    public DescribeServerlessStrategyResponse DescribeServerlessStrategy(DescribeServerlessStrategyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeServerlessStrategy", DescribeServerlessStrategyResponse.class);
    }

    /**
     *查询从可用区
     * @param req DescribeSlaveZonesRequest
     * @return DescribeSlaveZonesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeSlaveZonesResponse DescribeSlaveZones(DescribeSlaveZonesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeSlaveZones", DescribeSlaveZonesResponse.class);
    }

    /**
     *本接口（DescribeSupportProxyVersion）用于查询支持的数据库代理版本。
     * @param req DescribeSupportProxyVersionRequest
     * @return DescribeSupportProxyVersionResponse
     * @throws TencentCloudSDKException
     */
    public DescribeSupportProxyVersionResponse DescribeSupportProxyVersion(DescribeSupportProxyVersionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeSupportProxyVersion", DescribeSupportProxyVersionResponse.class);
    }

    /**
     *本接口（DescribeTasks）用于查询任务列表。
     * @param req DescribeTasksRequest
     * @return DescribeTasksResponse
     * @throws TencentCloudSDKException
     */
    public DescribeTasksResponse DescribeTasks(DescribeTasksRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeTasks", DescribeTasksResponse.class);
    }

    /**
     *查询备份保险箱关联的集群信息列表
     * @param req DescribeVaultBackupClusterInfoRequest
     * @return DescribeVaultBackupClusterInfoResponse
     * @throws TencentCloudSDKException
     */
    public DescribeVaultBackupClusterInfoResponse DescribeVaultBackupClusterInfo(DescribeVaultBackupClusterInfoRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeVaultBackupClusterInfo", DescribeVaultBackupClusterInfoResponse.class);
    }

    /**
     *查询备份保险箱列表，支持分页、筛选和排序
     * @param req DescribeVaultsRequest
     * @return DescribeVaultsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeVaultsResponse DescribeVaults(DescribeVaultsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeVaults", DescribeVaultsResponse.class);
    }

    /**
     *本接口（DescribeZones）用于查询可售卖地域可用区信息。
     * @param req DescribeZonesRequest
     * @return DescribeZonesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeZonesResponse DescribeZones(DescribeZonesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeZones", DescribeZonesResponse.class);
    }

    /**
     *本接口（DisassociateSecurityGroups）用于安全组批量解绑云资源。
     * @param req DisassociateSecurityGroupsRequest
     * @return DisassociateSecurityGroupsResponse
     * @throws TencentCloudSDKException
     */
    public DisassociateSecurityGroupsResponse DisassociateSecurityGroups(DisassociateSecurityGroupsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DisassociateSecurityGroups", DisassociateSecurityGroupsResponse.class);
    }

    /**
     *下载分析集群列表
     * @param req DownloadLibraDBClusterListRequest
     * @return DownloadLibraDBClusterListResponse
     * @throws TencentCloudSDKException
     */
    public DownloadLibraDBClusterListResponse DownloadLibraDBClusterList(DownloadLibraDBClusterListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DownloadLibraDBClusterList", DownloadLibraDBClusterListResponse.class);
    }

    /**
     *此接口（ExportInstanceErrorLogs）用于导出实例错误日志。
     * @param req ExportInstanceErrorLogsRequest
     * @return ExportInstanceErrorLogsResponse
     * @throws TencentCloudSDKException
     */
    public ExportInstanceErrorLogsResponse ExportInstanceErrorLogs(ExportInstanceErrorLogsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ExportInstanceErrorLogs", ExportInstanceErrorLogsResponse.class);
    }

    /**
     *本接口（ExportInstanceSlowQueries）用于导出实例慢日志。
     * @param req ExportInstanceSlowQueriesRequest
     * @return ExportInstanceSlowQueriesResponse
     * @throws TencentCloudSDKException
     */
    public ExportInstanceSlowQueriesResponse ExportInstanceSlowQueries(ExportInstanceSlowQueriesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ExportInstanceSlowQueries", ExportInstanceSlowQueriesResponse.class);
    }

    /**
     *资源包使用明细导出
     * @param req ExportResourcePackageDeductDetailsRequest
     * @return ExportResourcePackageDeductDetailsResponse
     * @throws TencentCloudSDKException
     */
    public ExportResourcePackageDeductDetailsResponse ExportResourcePackageDeductDetails(ExportResourcePackageDeductDetailsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ExportResourcePackageDeductDetails", ExportResourcePackageDeductDetailsResponse.class);
    }

    /**
     *本接口（GrantAccountPrivileges）用于批量授权账号权限。
     * @param req GrantAccountPrivilegesRequest
     * @return GrantAccountPrivilegesResponse
     * @throws TencentCloudSDKException
     */
    public GrantAccountPrivilegesResponse GrantAccountPrivileges(GrantAccountPrivilegesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GrantAccountPrivileges", GrantAccountPrivilegesResponse.class);
    }

    /**
     *本接口（InquirePriceCreate）用于新购集群的价格查询。
     * @param req InquirePriceCreateRequest
     * @return InquirePriceCreateResponse
     * @throws TencentCloudSDKException
     */
    public InquirePriceCreateResponse InquirePriceCreate(InquirePriceCreateRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "InquirePriceCreate", InquirePriceCreateResponse.class);
    }

    /**
     *变配预付费集群询价
     * @param req InquirePriceModifyRequest
     * @return InquirePriceModifyResponse
     * @throws TencentCloudSDKException
     */
    public InquirePriceModifyResponse InquirePriceModify(InquirePriceModifyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "InquirePriceModify", InquirePriceModifyResponse.class);
    }

    /**
     *此接口（InquirePriceMultiSpec）用于批量询价
     * @param req InquirePriceMultiSpecRequest
     * @return InquirePriceMultiSpecResponse
     * @throws TencentCloudSDKException
     */
    public InquirePriceMultiSpecResponse InquirePriceMultiSpec(InquirePriceMultiSpecRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "InquirePriceMultiSpec", InquirePriceMultiSpecResponse.class);
    }

    /**
     *本接口（InquirePriceRenew）用于查询续费集群价格。
     * @param req InquirePriceRenewRequest
     * @return InquirePriceRenewResponse
     * @throws TencentCloudSDKException
     */
    public InquirePriceRenewResponse InquirePriceRenew(InquirePriceRenewRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "InquirePriceRenew", InquirePriceRenewResponse.class);
    }

    /**
     *本接口（IsolateCluster）用于隔离集群。
     * @param req IsolateClusterRequest
     * @return IsolateClusterResponse
     * @throws TencentCloudSDKException
     */
    public IsolateClusterResponse IsolateCluster(IsolateClusterRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "IsolateCluster", IsolateClusterResponse.class);
    }

    /**
     *本接口(IsolateInstance)用于隔离实例。
     * @param req IsolateInstanceRequest
     * @return IsolateInstanceResponse
     * @throws TencentCloudSDKException
     */
    public IsolateInstanceResponse IsolateInstance(IsolateInstanceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "IsolateInstance", IsolateInstanceResponse.class);
    }

    /**
     *隔离 TDSQL-C 分析集群
     * @param req IsolateLibraDBClusterRequest
     * @return IsolateLibraDBClusterResponse
     * @throws TencentCloudSDKException
     */
    public IsolateLibraDBClusterResponse IsolateLibraDBCluster(IsolateLibraDBClusterRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "IsolateLibraDBCluster", IsolateLibraDBClusterResponse.class);
    }

    /**
     *本接口(IsolateLibraDBInstance)用于隔离的只读分析引擎实例。
     * @param req IsolateLibraDBInstanceRequest
     * @return IsolateLibraDBInstanceResponse
     * @throws TencentCloudSDKException
     */
    public IsolateLibraDBInstanceResponse IsolateLibraDBInstance(IsolateLibraDBInstanceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "IsolateLibraDBInstance", IsolateLibraDBInstanceResponse.class);
    }

    /**
     *本接口(ModifyAccountDescription)用于修改数据库账号描述信息。
     * @param req ModifyAccountDescriptionRequest
     * @return ModifyAccountDescriptionResponse
     * @throws TencentCloudSDKException
     */
    public ModifyAccountDescriptionResponse ModifyAccountDescription(ModifyAccountDescriptionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyAccountDescription", ModifyAccountDescriptionResponse.class);
    }

    /**
     *本接口（ModifyAccountHost）用于修改账号主机。
     * @param req ModifyAccountHostRequest
     * @return ModifyAccountHostResponse
     * @throws TencentCloudSDKException
     */
    public ModifyAccountHostResponse ModifyAccountHost(ModifyAccountHostRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyAccountHost", ModifyAccountHostResponse.class);
    }

    /**
     *本接口（ModifyAccountParams）用于修改账号配置。
     * @param req ModifyAccountParamsRequest
     * @return ModifyAccountParamsResponse
     * @throws TencentCloudSDKException
     */
    public ModifyAccountParamsResponse ModifyAccountParams(ModifyAccountParamsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyAccountParams", ModifyAccountParamsResponse.class);
    }

    /**
     *本接口（ModifyAccountPrivileges）用于修改账号库表权限。
     * @param req ModifyAccountPrivilegesRequest
     * @return ModifyAccountPrivilegesResponse
     * @throws TencentCloudSDKException
     */
    public ModifyAccountPrivilegesResponse ModifyAccountPrivileges(ModifyAccountPrivilegesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyAccountPrivileges", ModifyAccountPrivilegesResponse.class);
    }

    /**
     *本接口（ModifyAuditRuleTemplates）用于修改审计规则模板。
     * @param req ModifyAuditRuleTemplatesRequest
     * @return ModifyAuditRuleTemplatesResponse
     * @throws TencentCloudSDKException
     */
    public ModifyAuditRuleTemplatesResponse ModifyAuditRuleTemplates(ModifyAuditRuleTemplatesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyAuditRuleTemplates", ModifyAuditRuleTemplatesResponse.class);
    }

    /**
     *本接口(ModifyAuditService)用于修改云数据库审计日志保存时长、审计规则等服务配置。
     * @param req ModifyAuditServiceRequest
     * @return ModifyAuditServiceResponse
     * @throws TencentCloudSDKException
     */
    public ModifyAuditServiceResponse ModifyAuditService(ModifyAuditServiceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyAuditService", ModifyAuditServiceResponse.class);
    }

    /**
     *本接口（ModifyBackupConfig）用于修改指定集群的备份配置。
     * @param req ModifyBackupConfigRequest
     * @return ModifyBackupConfigResponse
     * @throws TencentCloudSDKException
     */
    public ModifyBackupConfigResponse ModifyBackupConfig(ModifyBackupConfigRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyBackupConfig", ModifyBackupConfigResponse.class);
    }

    /**
     *该接口用于修改用户当前地域的备份文件限制下载来源，可以设置内外网均可下载、仅内网可下载，或内网指定的vpc、ip可以下载。
     * @param req ModifyBackupDownloadRestrictionRequest
     * @return ModifyBackupDownloadRestrictionResponse
     * @throws TencentCloudSDKException
     */
    public ModifyBackupDownloadRestrictionResponse ModifyBackupDownloadRestriction(ModifyBackupDownloadRestrictionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyBackupDownloadRestriction", ModifyBackupDownloadRestrictionResponse.class);
    }

    /**
     *该接口用于修改用户当前地域的备份文件限制下载来源，可以设置内外网均可下载、仅内网可下载，或内网指定的vpc、ip可以下载。
     * @param req ModifyBackupDownloadUserRestrictionRequest
     * @return ModifyBackupDownloadUserRestrictionResponse
     * @throws TencentCloudSDKException
     */
    public ModifyBackupDownloadUserRestrictionResponse ModifyBackupDownloadUserRestriction(ModifyBackupDownloadUserRestrictionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyBackupDownloadUserRestriction", ModifyBackupDownloadUserRestrictionResponse.class);
    }

    /**
     *此接口（ModifyBackupName）用于修改备份文件备注名。
     * @param req ModifyBackupNameRequest
     * @return ModifyBackupNameResponse
     * @throws TencentCloudSDKException
     */
    public ModifyBackupNameResponse ModifyBackupName(ModifyBackupNameRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyBackupName", ModifyBackupNameResponse.class);
    }

    /**
     *该接口（ModifyBinlogConfig）用于修改Binlog配置
     * @param req ModifyBinlogConfigRequest
     * @return ModifyBinlogConfigResponse
     * @throws TencentCloudSDKException
     */
    public ModifyBinlogConfigResponse ModifyBinlogConfig(ModifyBinlogConfigRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyBinlogConfig", ModifyBinlogConfigResponse.class);
    }

    /**
     *此接口（ModifyBinlogSaveDays）用于修改集群Binlog保留天数。
     * @param req ModifyBinlogSaveDaysRequest
     * @return ModifyBinlogSaveDaysResponse
     * @throws TencentCloudSDKException
     */
    public ModifyBinlogSaveDaysResponse ModifyBinlogSaveDays(ModifyBinlogSaveDaysRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyBinlogSaveDays", ModifyBinlogSaveDaysResponse.class);
    }

    /**
     *修改集群Binlog和RedoLog自动拷贝到保险箱的配置
     * @param req ModifyClusterBinlogRedoLogAutoCopyVaultRequest
     * @return ModifyClusterBinlogRedoLogAutoCopyVaultResponse
     * @throws TencentCloudSDKException
     */
    public ModifyClusterBinlogRedoLogAutoCopyVaultResponse ModifyClusterBinlogRedoLogAutoCopyVault(ModifyClusterBinlogRedoLogAutoCopyVaultRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyClusterBinlogRedoLogAutoCopyVault", ModifyClusterBinlogRedoLogAutoCopyVaultResponse.class);
    }

    /**
     *本接口（ModifyClusterDatabase）用于修改数据库的账号授权。
     * @param req ModifyClusterDatabaseRequest
     * @return ModifyClusterDatabaseResponse
     * @throws TencentCloudSDKException
     */
    public ModifyClusterDatabaseResponse ModifyClusterDatabase(ModifyClusterDatabaseRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyClusterDatabase", ModifyClusterDatabaseResponse.class);
    }

    /**
     *开关全局加密
     * @param req ModifyClusterGlobalEncryptionRequest
     * @return ModifyClusterGlobalEncryptionResponse
     * @throws TencentCloudSDKException
     */
    public ModifyClusterGlobalEncryptionResponse ModifyClusterGlobalEncryption(ModifyClusterGlobalEncryptionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyClusterGlobalEncryption", ModifyClusterGlobalEncryptionResponse.class);
    }

    /**
     *修改集群级别
     * @param req ModifyClusterLevelRequest
     * @return ModifyClusterLevelResponse
     * @throws TencentCloudSDKException
     */
    public ModifyClusterLevelResponse ModifyClusterLevel(ModifyClusterLevelRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyClusterLevel", ModifyClusterLevelResponse.class);
    }

    /**
     *本接口（ModifyClusterName）用于修改集群名称。
     * @param req ModifyClusterNameRequest
     * @return ModifyClusterNameResponse
     * @throws TencentCloudSDKException
     */
    public ModifyClusterNameResponse ModifyClusterName(ModifyClusterNameRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyClusterName", ModifyClusterNameResponse.class);
    }

    /**
     *本接口（ModifyClusterParam）用于修改集群参数。
     * @param req ModifyClusterParamRequest
     * @return ModifyClusterParamResponse
     * @throws TencentCloudSDKException
     */
    public ModifyClusterParamResponse ModifyClusterParam(ModifyClusterParamRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyClusterParam", ModifyClusterParamResponse.class);
    }

    /**
     *本接口（ModifyClusterPasswordComplexity）用于修改/开启集群密码复杂度。
     * @param req ModifyClusterPasswordComplexityRequest
     * @return ModifyClusterPasswordComplexityResponse
     * @throws TencentCloudSDKException
     */
    public ModifyClusterPasswordComplexityResponse ModifyClusterPasswordComplexity(ModifyClusterPasswordComplexityRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyClusterPasswordComplexity", ModifyClusterPasswordComplexityResponse.class);
    }

    /**
     *更新集群的周期弹性策略
     * @param req ModifyClusterPeriodScalePolicyRequest
     * @return ModifyClusterPeriodScalePolicyResponse
     * @throws TencentCloudSDKException
     */
    public ModifyClusterPeriodScalePolicyResponse ModifyClusterPeriodScalePolicy(ModifyClusterPeriodScalePolicyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyClusterPeriodScalePolicy", ModifyClusterPeriodScalePolicyResponse.class);
    }

    /**
     *本接口（ModifyClusterReadOnly）用于修改集群只读开关。
     * @param req ModifyClusterReadOnlyRequest
     * @return ModifyClusterReadOnlyResponse
     * @throws TencentCloudSDKException
     */
    public ModifyClusterReadOnlyResponse ModifyClusterReadOnly(ModifyClusterReadOnlyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyClusterReadOnly", ModifyClusterReadOnlyResponse.class);
    }

    /**
     *本接口（ModifyClusterSlaveZone）用于变更集群的备可用区。
     * @param req ModifyClusterSlaveZoneRequest
     * @return ModifyClusterSlaveZoneResponse
     * @throws TencentCloudSDKException
     */
    public ModifyClusterSlaveZoneResponse ModifyClusterSlaveZone(ModifyClusterSlaveZoneRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyClusterSlaveZone", ModifyClusterSlaveZoneResponse.class);
    }

    /**
     *本接口（ModifyClusterStorage）用于调整包年包月存储容量。
     * @param req ModifyClusterStorageRequest
     * @return ModifyClusterStorageResponse
     * @throws TencentCloudSDKException
     */
    public ModifyClusterStorageResponse ModifyClusterStorage(ModifyClusterStorageRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyClusterStorage", ModifyClusterStorageResponse.class);
    }

    /**
     *本接口（ModifyDBInstanceSecurityGroups）用于修改实例绑定的安全组。
     * @param req ModifyDBInstanceSecurityGroupsRequest
     * @return ModifyDBInstanceSecurityGroupsResponse
     * @throws TencentCloudSDKException
     */
    public ModifyDBInstanceSecurityGroupsResponse ModifyDBInstanceSecurityGroups(ModifyDBInstanceSecurityGroupsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyDBInstanceSecurityGroups", ModifyDBInstanceSecurityGroupsResponse.class);
    }

    /**
     *本接口(ModifyInstanceName)用于修改实例名称。
     * @param req ModifyInstanceNameRequest
     * @return ModifyInstanceNameResponse
     * @throws TencentCloudSDKException
     */
    public ModifyInstanceNameResponse ModifyInstanceName(ModifyInstanceNameRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyInstanceName", ModifyInstanceNameResponse.class);
    }

    /**
     *本接口（ModifyInstanceParam）用于修改实例参数。
     * @param req ModifyInstanceParamRequest
     * @return ModifyInstanceParamResponse
     * @throws TencentCloudSDKException
     */
    public ModifyInstanceParamResponse ModifyInstanceParam(ModifyInstanceParamRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyInstanceParam", ModifyInstanceParamResponse.class);
    }

    /**
     *本接口（ModifyInstanceUpgradeLimitDays）用于修改实例内核小版本的升级限制时间。
     * @param req ModifyInstanceUpgradeLimitDaysRequest
     * @return ModifyInstanceUpgradeLimitDaysResponse
     * @throws TencentCloudSDKException
     */
    public ModifyInstanceUpgradeLimitDaysResponse ModifyInstanceUpgradeLimitDays(ModifyInstanceUpgradeLimitDaysRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyInstanceUpgradeLimitDays", ModifyInstanceUpgradeLimitDaysResponse.class);
    }

    /**
     *本接口（ModifyLibraDBClusterAccountDescription）用于修改分析集群账号描述
     * @param req ModifyLibraDBClusterAccountDescriptionRequest
     * @return ModifyLibraDBClusterAccountDescriptionResponse
     * @throws TencentCloudSDKException
     */
    public ModifyLibraDBClusterAccountDescriptionResponse ModifyLibraDBClusterAccountDescription(ModifyLibraDBClusterAccountDescriptionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyLibraDBClusterAccountDescription", ModifyLibraDBClusterAccountDescriptionResponse.class);
    }

    /**
     *本接口（ModifyLibraDBClusterAccountHost）用于修改分析集群账号的可登录主机信息
     * @param req ModifyLibraDBClusterAccountHostRequest
     * @return ModifyLibraDBClusterAccountHostResponse
     * @throws TencentCloudSDKException
     */
    public ModifyLibraDBClusterAccountHostResponse ModifyLibraDBClusterAccountHost(ModifyLibraDBClusterAccountHostRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyLibraDBClusterAccountHost", ModifyLibraDBClusterAccountHostResponse.class);
    }

    /**
     *本接口（ModifyLibraDBClusterAccountPrivilege）用于修改分析集群账号权限
     * @param req ModifyLibraDBClusterAccountPrivilegeRequest
     * @return ModifyLibraDBClusterAccountPrivilegeResponse
     * @throws TencentCloudSDKException
     */
    public ModifyLibraDBClusterAccountPrivilegeResponse ModifyLibraDBClusterAccountPrivilege(ModifyLibraDBClusterAccountPrivilegeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyLibraDBClusterAccountPrivilege", ModifyLibraDBClusterAccountPrivilegeResponse.class);
    }

    /**
     *本接口（ModifyLibraDBClusterDataSource）用于修改 TDSQL-C 分析集群数据源
     * @param req ModifyLibraDBClusterDataSourceRequest
     * @return ModifyLibraDBClusterDataSourceResponse
     * @throws TencentCloudSDKException
     */
    public ModifyLibraDBClusterDataSourceResponse ModifyLibraDBClusterDataSource(ModifyLibraDBClusterDataSourceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyLibraDBClusterDataSource", ModifyLibraDBClusterDataSourceResponse.class);
    }

    /**
     *修改分析集群名称
     * @param req ModifyLibraDBClusterNameRequest
     * @return ModifyLibraDBClusterNameResponse
     * @throws TencentCloudSDKException
     */
    public ModifyLibraDBClusterNameResponse ModifyLibraDBClusterName(ModifyLibraDBClusterNameRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyLibraDBClusterName", ModifyLibraDBClusterNameResponse.class);
    }

    /**
     *修改分析集群项目 ID
     * @param req ModifyLibraDBClusterProjectRequest
     * @return ModifyLibraDBClusterProjectResponse
     * @throws TencentCloudSDKException
     */
    public ModifyLibraDBClusterProjectResponse ModifyLibraDBClusterProject(ModifyLibraDBClusterProjectRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyLibraDBClusterProject", ModifyLibraDBClusterProjectResponse.class);
    }

    /**
     *本接口（ModifyLibraDBClusterReplicationObject）用于修改分析集群同步对象
     * @param req ModifyLibraDBClusterReplicationObjectRequest
     * @return ModifyLibraDBClusterReplicationObjectResponse
     * @throws TencentCloudSDKException
     */
    public ModifyLibraDBClusterReplicationObjectResponse ModifyLibraDBClusterReplicationObject(ModifyLibraDBClusterReplicationObjectRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyLibraDBClusterReplicationObject", ModifyLibraDBClusterReplicationObjectResponse.class);
    }

    /**
     *本接口（ModifyLibraDBForwardConfig）用于修改只读分析实例自动转发参数
     * @param req ModifyLibraDBForwardConfigRequest
     * @return ModifyLibraDBForwardConfigResponse
     * @throws TencentCloudSDKException
     */
    public ModifyLibraDBForwardConfigResponse ModifyLibraDBForwardConfig(ModifyLibraDBForwardConfigRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyLibraDBForwardConfig", ModifyLibraDBForwardConfigResponse.class);
    }

    /**
     *本接口（ModifyMaintainPeriodConfig）用于修改维护时间配置。
     * @param req ModifyMaintainPeriodConfigRequest
     * @return ModifyMaintainPeriodConfigResponse
     * @throws TencentCloudSDKException
     */
    public ModifyMaintainPeriodConfigResponse ModifyMaintainPeriodConfig(ModifyMaintainPeriodConfigRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyMaintainPeriodConfig", ModifyMaintainPeriodConfigResponse.class);
    }

    /**
     *本接口（ModifyParamTemplate）用于修改用户参数模板。
     * @param req ModifyParamTemplateRequest
     * @return ModifyParamTemplateResponse
     * @throws TencentCloudSDKException
     */
    public ModifyParamTemplateResponse ModifyParamTemplate(ModifyParamTemplateRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyParamTemplate", ModifyParamTemplateResponse.class);
    }

    /**
     *本接口（ModifyProxyDesc）用于修改数据库代理描述。
     * @param req ModifyProxyDescRequest
     * @return ModifyProxyDescResponse
     * @throws TencentCloudSDKException
     */
    public ModifyProxyDescResponse ModifyProxyDesc(ModifyProxyDescRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyProxyDesc", ModifyProxyDescResponse.class);
    }

    /**
     *本接口（ModifyProxyRwSplit）用于配置数据库代理读写分离。
     * @param req ModifyProxyRwSplitRequest
     * @return ModifyProxyRwSplitResponse
     * @throws TencentCloudSDKException
     */
    public ModifyProxyRwSplitResponse ModifyProxyRwSplit(ModifyProxyRwSplitRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyProxyRwSplit", ModifyProxyRwSplitResponse.class);
    }

    /**
     *本接口（ModifyResourcePackageClusters）用于修改资源包与集群之间的绑定关系。
     * @param req ModifyResourcePackageClustersRequest
     * @return ModifyResourcePackageClustersResponse
     * @throws TencentCloudSDKException
     */
    public ModifyResourcePackageClustersResponse ModifyResourcePackageClusters(ModifyResourcePackageClustersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyResourcePackageClusters", ModifyResourcePackageClustersResponse.class);
    }

    /**
     *本接口（ModifyResourcePackageName）用于修改资源包名称。
     * @param req ModifyResourcePackageNameRequest
     * @return ModifyResourcePackageNameResponse
     * @throws TencentCloudSDKException
     */
    public ModifyResourcePackageNameResponse ModifyResourcePackageName(ModifyResourcePackageNameRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyResourcePackageName", ModifyResourcePackageNameResponse.class);
    }

    /**
     *修改已绑定资源包抵扣优先级
     * @param req ModifyResourcePackagesDeductionPriorityRequest
     * @return ModifyResourcePackagesDeductionPriorityResponse
     * @throws TencentCloudSDKException
     */
    public ModifyResourcePackagesDeductionPriorityResponse ModifyResourcePackagesDeductionPriority(ModifyResourcePackagesDeductionPriorityRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyResourcePackagesDeductionPriority", ModifyResourcePackagesDeductionPriorityResponse.class);
    }

    /**
     *更换SSL证书
     * @param req ModifySSLRequest
     * @return ModifySSLResponse
     * @throws TencentCloudSDKException
     */
    public ModifySSLResponse ModifySSL(ModifySSLRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifySSL", ModifySSLResponse.class);
    }

    /**
     *修改serverless策略
     * @param req ModifyServerlessStrategyRequest
     * @return ModifyServerlessStrategyResponse
     * @throws TencentCloudSDKException
     */
    public ModifyServerlessStrategyResponse ModifyServerlessStrategy(ModifyServerlessStrategyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyServerlessStrategy", ModifyServerlessStrategyResponse.class);
    }

    /**
     *本接口（ModifySnapBackupCrossRegionConfig）用于修改指定集群的快照备份跨地域配置。
     * @param req ModifySnapBackupCrossRegionConfigRequest
     * @return ModifySnapBackupCrossRegionConfigResponse
     * @throws TencentCloudSDKException
     */
    public ModifySnapBackupCrossRegionConfigResponse ModifySnapBackupCrossRegionConfig(ModifySnapBackupCrossRegionConfigRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifySnapBackupCrossRegionConfig", ModifySnapBackupCrossRegionConfigResponse.class);
    }

    /**
     *修改备份保险箱配置，包括名称、描述、保留时长、加密密钥、锁定时间等
     * @param req ModifyVaultRequest
     * @return ModifyVaultResponse
     * @throws TencentCloudSDKException
     */
    public ModifyVaultResponse ModifyVault(ModifyVaultRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyVault", ModifyVaultResponse.class);
    }

    /**
     *本接口（ModifyVipVport）用于修改实例组ip，端口。
     * @param req ModifyVipVportRequest
     * @return ModifyVipVportResponse
     * @throws TencentCloudSDKException
     */
    public ModifyVipVportResponse ModifyVipVport(ModifyVipVportRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyVipVport", ModifyVipVportResponse.class);
    }

    /**
     *本接口（OfflineCluster）用于销毁集群。
     * @param req OfflineClusterRequest
     * @return OfflineClusterResponse
     * @throws TencentCloudSDKException
     */
    public OfflineClusterResponse OfflineCluster(OfflineClusterRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "OfflineCluster", OfflineClusterResponse.class);
    }

    /**
     *本接口（OfflineInstance）用于销毁实例。
     * @param req OfflineInstanceRequest
     * @return OfflineInstanceResponse
     * @throws TencentCloudSDKException
     */
    public OfflineInstanceResponse OfflineInstance(OfflineInstanceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "OfflineInstance", OfflineInstanceResponse.class);
    }

    /**
     *下线分析集群
     * @param req OfflineLibraDBClusterRequest
     * @return OfflineLibraDBClusterResponse
     * @throws TencentCloudSDKException
     */
    public OfflineLibraDBClusterResponse OfflineLibraDBCluster(OfflineLibraDBClusterRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "OfflineLibraDBCluster", OfflineLibraDBClusterResponse.class);
    }

    /**
     *本接口(OfflineLibraDBInstance)用于下线的只读分析引擎实例。
     * @param req OfflineLibraDBInstanceRequest
     * @return OfflineLibraDBInstanceResponse
     * @throws TencentCloudSDKException
     */
    public OfflineLibraDBInstanceResponse OfflineLibraDBInstance(OfflineLibraDBInstanceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "OfflineLibraDBInstance", OfflineLibraDBInstanceResponse.class);
    }

    /**
     *本接口(OpenAIOptimizer)用于开启实例的AI优化器开关。
     * @param req OpenAIOptimizerRequest
     * @return OpenAIOptimizerResponse
     * @throws TencentCloudSDKException
     */
    public OpenAIOptimizerResponse OpenAIOptimizer(OpenAIOptimizerRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "OpenAIOptimizer", OpenAIOptimizerResponse.class);
    }

    /**
     *本接口（OpenAuditService）用于为实例开通数据库审计服务。
     * @param req OpenAuditServiceRequest
     * @return OpenAuditServiceResponse
     * @throws TencentCloudSDKException
     */
    public OpenAuditServiceResponse OpenAuditService(OpenAuditServiceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "OpenAuditService", OpenAuditServiceResponse.class);
    }

    /**
     *本接口（OpenClusterPasswordComplexity）用于开启自定义密码复杂度功能。
     * @param req OpenClusterPasswordComplexityRequest
     * @return OpenClusterPasswordComplexityResponse
     * @throws TencentCloudSDKException
     */
    public OpenClusterPasswordComplexityResponse OpenClusterPasswordComplexity(OpenClusterPasswordComplexityRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "OpenClusterPasswordComplexity", OpenClusterPasswordComplexityResponse.class);
    }

    /**
     *本接口（OpenClusterReadOnlyInstanceGroupAccess）用于开启只读实例组接入。
     * @param req OpenClusterReadOnlyInstanceGroupAccessRequest
     * @return OpenClusterReadOnlyInstanceGroupAccessResponse
     * @throws TencentCloudSDKException
     */
    public OpenClusterReadOnlyInstanceGroupAccessResponse OpenClusterReadOnlyInstanceGroupAccess(OpenClusterReadOnlyInstanceGroupAccessRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "OpenClusterReadOnlyInstanceGroupAccess", OpenClusterReadOnlyInstanceGroupAccessResponse.class);
    }

    /**
     *开通集群透明加密
     * @param req OpenClusterTransparentEncryptRequest
     * @return OpenClusterTransparentEncryptResponse
     * @throws TencentCloudSDKException
     */
    public OpenClusterTransparentEncryptResponse OpenClusterTransparentEncrypt(OpenClusterTransparentEncryptRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "OpenClusterTransparentEncrypt", OpenClusterTransparentEncryptResponse.class);
    }

    /**
     *本接口（OpenReadOnlyInstanceExclusiveAccess）用于开通只读实例独有访问接入组。
     * @param req OpenReadOnlyInstanceExclusiveAccessRequest
     * @return OpenReadOnlyInstanceExclusiveAccessResponse
     * @throws TencentCloudSDKException
     */
    public OpenReadOnlyInstanceExclusiveAccessResponse OpenReadOnlyInstanceExclusiveAccess(OpenReadOnlyInstanceExclusiveAccessRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "OpenReadOnlyInstanceExclusiveAccess", OpenReadOnlyInstanceExclusiveAccessResponse.class);
    }

    /**
     *开启SSL加密
     * @param req OpenSSLRequest
     * @return OpenSSLResponse
     * @throws TencentCloudSDKException
     */
    public OpenSSLResponse OpenSSL(OpenSSLRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "OpenSSL", OpenSSLResponse.class);
    }

    /**
     *本接口（OpenWan）用于开通外网。
     * @param req OpenWanRequest
     * @return OpenWanResponse
     * @throws TencentCloudSDKException
     */
    public OpenWanResponse OpenWan(OpenWanRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "OpenWan", OpenWanResponse.class);
    }

    /**
     *本接口（PauseServerless）用于暂停 serverless 集群。
     * @param req PauseServerlessRequest
     * @return PauseServerlessResponse
     * @throws TencentCloudSDKException
     */
    public PauseServerlessResponse PauseServerless(PauseServerlessRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "PauseServerless", PauseServerlessResponse.class);
    }

    /**
     *本接口（RefundResourcePackage）用于资源包退款。
     * @param req RefundResourcePackageRequest
     * @return RefundResourcePackageResponse
     * @throws TencentCloudSDKException
     */
    public RefundResourcePackageResponse RefundResourcePackage(RefundResourcePackageRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RefundResourcePackage", RefundResourcePackageResponse.class);
    }

    /**
     *本接口（ReloadBalanceProxyNode）用于负载均衡数据库代理。
     * @param req ReloadBalanceProxyNodeRequest
     * @return ReloadBalanceProxyNodeResponse
     * @throws TencentCloudSDKException
     */
    public ReloadBalanceProxyNodeResponse ReloadBalanceProxyNode(ReloadBalanceProxyNodeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ReloadBalanceProxyNode", ReloadBalanceProxyNodeResponse.class);
    }

    /**
     *本接口（RemoveClusterSlaveZone）用于关闭集群多可用区部署。
     * @param req RemoveClusterSlaveZoneRequest
     * @return RemoveClusterSlaveZoneResponse
     * @throws TencentCloudSDKException
     */
    public RemoveClusterSlaveZoneResponse RemoveClusterSlaveZone(RemoveClusterSlaveZoneRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RemoveClusterSlaveZone", RemoveClusterSlaveZoneResponse.class);
    }

    /**
     *续费集群
     * @param req RenewClustersRequest
     * @return RenewClustersResponse
     * @throws TencentCloudSDKException
     */
    public RenewClustersResponse RenewClusters(RenewClustersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RenewClusters", RenewClustersResponse.class);
    }

    /**
     *续费分析集群
     * @param req RenewLibraDBClustersRequest
     * @return RenewLibraDBClustersResponse
     * @throws TencentCloudSDKException
     */
    public RenewLibraDBClustersResponse RenewLibraDBClusters(RenewLibraDBClustersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RenewLibraDBClusters", RenewLibraDBClustersResponse.class);
    }

    /**
     *回放实例审计日志
     * @param req ReplayInstanceAuditLogRequest
     * @return ReplayInstanceAuditLogResponse
     * @throws TencentCloudSDKException
     */
    public ReplayInstanceAuditLogResponse ReplayInstanceAuditLog(ReplayInstanceAuditLogRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ReplayInstanceAuditLog", ReplayInstanceAuditLogResponse.class);
    }

    /**
     *本接口（ResetAccountPassword）用于修改数据库账号密码。
     * @param req ResetAccountPasswordRequest
     * @return ResetAccountPasswordResponse
     * @throws TencentCloudSDKException
     */
    public ResetAccountPasswordResponse ResetAccountPassword(ResetAccountPasswordRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ResetAccountPassword", ResetAccountPasswordResponse.class);
    }

    /**
     *修改分析集群账号密码
     * @param req ResetLibraDBClusterAccountPasswordRequest
     * @return ResetLibraDBClusterAccountPasswordResponse
     * @throws TencentCloudSDKException
     */
    public ResetLibraDBClusterAccountPasswordResponse ResetLibraDBClusterAccountPassword(ResetLibraDBClusterAccountPasswordRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ResetLibraDBClusterAccountPassword", ResetLibraDBClusterAccountPasswordResponse.class);
    }

    /**
     *本接口（RestartInstance）用于重启实例。
     * @param req RestartInstanceRequest
     * @return RestartInstanceResponse
     * @throws TencentCloudSDKException
     */
    public RestartInstanceResponse RestartInstance(RestartInstanceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RestartInstance", RestartInstanceResponse.class);
    }

    /**
     *重启只读分析引擎
     * @param req RestartLibraDBInstanceRequest
     * @return RestartLibraDBInstanceResponse
     * @throws TencentCloudSDKException
     */
    public RestartLibraDBInstanceResponse RestartLibraDBInstance(RestartLibraDBInstanceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RestartLibraDBInstance", RestartLibraDBInstanceResponse.class);
    }

    /**
     *本接口（ResumeServerless）用于恢复 serverless 集群（启动暂停的集群）。
     * @param req ResumeServerlessRequest
     * @return ResumeServerlessResponse
     * @throws TencentCloudSDKException
     */
    public ResumeServerlessResponse ResumeServerless(ResumeServerlessRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ResumeServerless", ResumeServerlessResponse.class);
    }

    /**
     *本接口（RevokeAccountPrivileges）用于批量回收账号权限。
     * @param req RevokeAccountPrivilegesRequest
     * @return RevokeAccountPrivilegesResponse
     * @throws TencentCloudSDKException
     */
    public RevokeAccountPrivilegesResponse RevokeAccountPrivileges(RevokeAccountPrivilegesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RevokeAccountPrivileges", RevokeAccountPrivilegesResponse.class);
    }

    /**
     *本接口（RollBackCluster）用于集群回档。
     * @param req RollBackClusterRequest
     * @return RollBackClusterResponse
     * @throws TencentCloudSDKException
     */
    public RollBackClusterResponse RollBackCluster(RollBackClusterRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RollBackCluster", RollBackClusterResponse.class);
    }

    /**
     *本接口（RollbackToNewCluster）用于回档到新集群。
     * @param req RollbackToNewClusterRequest
     * @return RollbackToNewClusterResponse
     * @throws TencentCloudSDKException
     */
    public RollbackToNewClusterResponse RollbackToNewCluster(RollbackToNewClusterRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RollbackToNewCluster", RollbackToNewClusterResponse.class);
    }

    /**
     *本接口（SearchClusterDatabases）用于搜索集群数据库列表。
     * @param req SearchClusterDatabasesRequest
     * @return SearchClusterDatabasesResponse
     * @throws TencentCloudSDKException
     */
    public SearchClusterDatabasesResponse SearchClusterDatabases(SearchClusterDatabasesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "SearchClusterDatabases", SearchClusterDatabasesResponse.class);
    }

    /**
     *本接口（SearchClusterTables）用于搜索集群数据表列表。
     * @param req SearchClusterTablesRequest
     * @return SearchClusterTablesResponse
     * @throws TencentCloudSDKException
     */
    public SearchClusterTablesResponse SearchClusterTables(SearchClusterTablesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "SearchClusterTables", SearchClusterTablesResponse.class);
    }

    /**
     *将普通集群转换为Serverless集群
     * @param req SetInstanceServerlessQuotaRequest
     * @return SetInstanceServerlessQuotaResponse
     * @throws TencentCloudSDKException
     */
    public SetInstanceServerlessQuotaResponse SetInstanceServerlessQuota(SetInstanceServerlessQuotaRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "SetInstanceServerlessQuota", SetInstanceServerlessQuotaResponse.class);
    }

    /**
     *设置 TDSQL-C 分析集群是否续费
     * @param req SetLibraDBClusterRenewFlagRequest
     * @return SetLibraDBClusterRenewFlagResponse
     * @throws TencentCloudSDKException
     */
    public SetLibraDBClusterRenewFlagResponse SetLibraDBClusterRenewFlag(SetLibraDBClusterRenewFlagRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "SetLibraDBClusterRenewFlag", SetLibraDBClusterRenewFlagResponse.class);
    }

    /**
     *本接口（SetRenewFlag）用于设置实例的自动续费功能。
     * @param req SetRenewFlagRequest
     * @return SetRenewFlagResponse
     * @throws TencentCloudSDKException
     */
    public SetRenewFlagResponse SetRenewFlag(SetRenewFlagRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "SetRenewFlag", SetRenewFlagResponse.class);
    }

    /**
     *本接口（StartCLSDelivery）用于开启日志投递功能。
     * @param req StartCLSDeliveryRequest
     * @return StartCLSDeliveryResponse
     * @throws TencentCloudSDKException
     */
    public StartCLSDeliveryResponse StartCLSDelivery(StartCLSDeliveryRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "StartCLSDelivery", StartCLSDeliveryResponse.class);
    }

    /**
     *本接口（StopCLSDelivery）用于停止日志投递功能。
     * @param req StopCLSDeliveryRequest
     * @return StopCLSDeliveryResponse
     * @throws TencentCloudSDKException
     */
    public StopCLSDeliveryResponse StopCLSDelivery(StopCLSDeliveryRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "StopCLSDelivery", StopCLSDeliveryResponse.class);
    }

    /**
     *本接口（SwitchClusterVpc）用于更换集群vpc。
     * @param req SwitchClusterVpcRequest
     * @return SwitchClusterVpcResponse
     * @throws TencentCloudSDKException
     */
    public SwitchClusterVpcResponse SwitchClusterVpc(SwitchClusterVpcRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "SwitchClusterVpc", SwitchClusterVpcResponse.class);
    }

    /**
     *本接口（SwitchClusterZone）用于切换集群的主备可用区。
     * @param req SwitchClusterZoneRequest
     * @return SwitchClusterZoneResponse
     * @throws TencentCloudSDKException
     */
    public SwitchClusterZoneResponse SwitchClusterZone(SwitchClusterZoneRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "SwitchClusterZone", SwitchClusterZoneResponse.class);
    }

    /**
     *本接口（SwitchProxyVpc）用于更换数据库代理vpc。
     * @param req SwitchProxyVpcRequest
     * @return SwitchProxyVpcResponse
     * @throws TencentCloudSDKException
     */
    public SwitchProxyVpcResponse SwitchProxyVpc(SwitchProxyVpcRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "SwitchProxyVpc", SwitchProxyVpcResponse.class);
    }

    /**
     *本接口（TransferClusterPrepayToPostpay）用于将预付费集群转为后付费集群
     * @param req TransferClusterPrepayToPostpayRequest
     * @return TransferClusterPrepayToPostpayResponse
     * @throws TencentCloudSDKException
     */
    public TransferClusterPrepayToPostpayResponse TransferClusterPrepayToPostpay(TransferClusterPrepayToPostpayRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "TransferClusterPrepayToPostpay", TransferClusterPrepayToPostpayResponse.class);
    }

    /**
     *本接口（TransferClusterZone）用于发起跨可用区迁移。
     * @param req TransferClusterZoneRequest
     * @return TransferClusterZoneResponse
     * @throws TencentCloudSDKException
     */
    public TransferClusterZoneResponse TransferClusterZone(TransferClusterZoneRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "TransferClusterZone", TransferClusterZoneResponse.class);
    }

    /**
     *本接口（TransferStoragePrepayToPostpay）用于将预付费存储转为后付费存储
     * @param req TransferStoragePrepayToPostpayRequest
     * @return TransferStoragePrepayToPostpayResponse
     * @throws TencentCloudSDKException
     */
    public TransferStoragePrepayToPostpayResponse TransferStoragePrepayToPostpay(TransferStoragePrepayToPostpayRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "TransferStoragePrepayToPostpay", TransferStoragePrepayToPostpayResponse.class);
    }

    /**
     *本接口（UnbindClusterResourcePackages）用于解除资源包与集群之间的绑定关系。
     * @param req UnbindClusterResourcePackagesRequest
     * @return UnbindClusterResourcePackagesResponse
     * @throws TencentCloudSDKException
     */
    public UnbindClusterResourcePackagesResponse UnbindClusterResourcePackages(UnbindClusterResourcePackagesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UnbindClusterResourcePackages", UnbindClusterResourcePackagesResponse.class);
    }

    /**
     *本接口（UpgradeClusterVersion）用于更新内核小版本。
     * @param req UpgradeClusterVersionRequest
     * @return UpgradeClusterVersionResponse
     * @throws TencentCloudSDKException
     */
    public UpgradeClusterVersionResponse UpgradeClusterVersion(UpgradeClusterVersionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpgradeClusterVersion", UpgradeClusterVersionResponse.class);
    }

    /**
     *本接口（UpgradeInstance）用于实例变配。
     * @param req UpgradeInstanceRequest
     * @return UpgradeInstanceResponse
     * @throws TencentCloudSDKException
     */
    public UpgradeInstanceResponse UpgradeInstance(UpgradeInstanceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpgradeInstance", UpgradeInstanceResponse.class);
    }

    /**
     *本接口（UpgradeProxy）用于升级数据库代理配置。
     * @param req UpgradeProxyRequest
     * @return UpgradeProxyResponse
     * @throws TencentCloudSDKException
     */
    public UpgradeProxyResponse UpgradeProxy(UpgradeProxyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpgradeProxy", UpgradeProxyResponse.class);
    }

    /**
     *本接口（UpgradeProxyVersion）用于升级数据库代理版本。
     * @param req UpgradeProxyVersionRequest
     * @return UpgradeProxyVersionResponse
     * @throws TencentCloudSDKException
     */
    public UpgradeProxyVersionResponse UpgradeProxyVersion(UpgradeProxyVersionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpgradeProxyVersion", UpgradeProxyVersionResponse.class);
    }

}
