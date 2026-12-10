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
package com.tencentcloudapi.goosefs.v20220519;

import java.lang.reflect.Type;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.tencentcloudapi.common.exception.TencentCloudSDKException;
import com.tencentcloudapi.common.AbstractClient;
import com.tencentcloudapi.common.profile.ClientProfile;
import com.tencentcloudapi.common.JsonResponseModel;
import com.tencentcloudapi.common.Credential;
import com.tencentcloudapi.goosefs.v20220519.models.*;

public class GoosefsClient extends AbstractClient{
    private static String endpoint = "goosefs.tencentcloudapi.com";
    private static String service = "goosefs";
    private static String version = "2022-05-19";

    public GoosefsClient(Credential credential, String region) {
        this(credential, region, new ClientProfile());
    }

    public GoosefsClient(Credential credential, String region, ClientProfile profile) {
        super(GoosefsClient.endpoint, GoosefsClient.version, credential, region, profile);
    }

    /**
     *为客户端节点添加跨vpc或子网访问能力
     * @param req AddCrossVpcSubnetSupportForClientNodeRequest
     * @return AddCrossVpcSubnetSupportForClientNodeResponse
     * @throws TencentCloudSDKException
     */
    public AddCrossVpcSubnetSupportForClientNodeResponse AddCrossVpcSubnetSupportForClientNode(AddCrossVpcSubnetSupportForClientNodeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "AddCrossVpcSubnetSupportForClientNode", AddCrossVpcSubnetSupportForClientNodeResponse.class);
    }

    /**
     *为文件系统关联Bucket
     * @param req AttachFileSystemBucketRequest
     * @return AttachFileSystemBucketResponse
     * @throws TencentCloudSDKException
     */
    public AttachFileSystemBucketResponse AttachFileSystemBucket(AttachFileSystemBucketRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "AttachFileSystemBucket", AttachFileSystemBucketResponse.class);
    }

    /**
     *批量添加客户端节点
     * @param req BatchAddClientNodesRequest
     * @return BatchAddClientNodesResponse
     * @throws TencentCloudSDKException
     */
    public BatchAddClientNodesResponse BatchAddClientNodes(BatchAddClientNodesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "BatchAddClientNodes", BatchAddClientNodesResponse.class);
    }

    /**
     *批量删除客户端节点
     * @param req BatchDeleteClientNodesRequest
     * @return BatchDeleteClientNodesResponse
     * @throws TencentCloudSDKException
     */
    public BatchDeleteClientNodesResponse BatchDeleteClientNodes(BatchDeleteClientNodesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "BatchDeleteClientNodes", BatchDeleteClientNodesResponse.class);
    }

    /**
     *生成客户端的挂载命令
     * @param req BuildClientNodeMountCommandRequest
     * @return BuildClientNodeMountCommandResponse
     * @throws TencentCloudSDKException
     */
    public BuildClientNodeMountCommandResponse BuildClientNodeMountCommand(BuildClientNodeMountCommandRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "BuildClientNodeMountCommand", BuildClientNodeMountCommandResponse.class);
    }

    /**
     *构建客户端集群
     * @param req BuildCustomerClusterRequest
     * @return BuildCustomerClusterResponse
     * @throws TencentCloudSDKException
     */
    public BuildCustomerClusterResponse BuildCustomerCluster(BuildCustomerClusterRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "BuildCustomerCluster", BuildCustomerClusterResponse.class);
    }

    /**
     *取消单个预热任务，仅任务在 waiting、running 状态时可以调用此接口。注意，该接口需要 GooseFS 集群版本 ≥ 1.5.1。
     * @param req CancelLoadTaskRequest
     * @return CancelLoadTaskResponse
     * @throws TencentCloudSDKException
     */
    public CancelLoadTaskResponse CancelLoadTask(CancelLoadTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CancelLoadTask", CancelLoadTaskResponse.class);
    }

    /**
     *取消正在执行的扫描任务，正在扫描的任务取消后没有结果
     * @param req CancelPolicyRuleExecuteRecordRequest
     * @return CancelPolicyRuleExecuteRecordResponse
     * @throws TencentCloudSDKException
     */
    public CancelPolicyRuleExecuteRecordResponse CancelPolicyRuleExecuteRecord(CancelPolicyRuleExecuteRecordRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CancelPolicyRuleExecuteRecord", CancelPolicyRuleExecuteRecordResponse.class);
    }

    /**
     *创建数据流通任务,包括从将文件系统的数据上传到存储桶下, 以及从存储桶下载到文件系统里。
     * @param req CreateDataRepositoryTaskRequest
     * @return CreateDataRepositoryTaskResponse
     * @throws TencentCloudSDKException
     */
    public CreateDataRepositoryTaskResponse CreateDataRepositoryTask(CreateDataRepositoryTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateDataRepositoryTask", CreateDataRepositoryTaskResponse.class);
    }

    /**
     *创建文件系统
     * @param req CreateFileSystemRequest
     * @return CreateFileSystemResponse
     * @throws TencentCloudSDKException
     */
    public CreateFileSystemResponse CreateFileSystem(CreateFileSystemRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateFileSystem", CreateFileSystemResponse.class);
    }

    /**
     *创建Fileset
     * @param req CreateFilesetRequest
     * @return CreateFilesetResponse
     * @throws TencentCloudSDKException
     */
    public CreateFilesetResponse CreateFileset(CreateFilesetRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateFileset", CreateFilesetResponse.class);
    }

    /**
     *GooseFS 预热相关接口，用于下发，列出，查询，修改预热任务。用于元数据预热、数据预热场景。 注意，该接口需要 GooseFS 集群版本 ≥ 1.5.1。
     * @param req CreateLoadTaskRequest
     * @return CreateLoadTaskResponse
     * @throws TencentCloudSDKException
     */
    public CreateLoadTaskResponse CreateLoadTask(CreateLoadTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateLoadTask", CreateLoadTaskResponse.class);
    }

    /**
     *创建数据洞察任务
     * @param req CreatePolicyRuleRequest
     * @return CreatePolicyRuleResponse
     * @throws TencentCloudSDKException
     */
    public CreatePolicyRuleResponse CreatePolicyRule(CreatePolicyRuleRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreatePolicyRule", CreatePolicyRuleResponse.class);
    }

    /**
     *创建用户配额
     * @param req CreateUserQuotaRequest
     * @return CreateUserQuotaResponse
     * @throws TencentCloudSDKException
     */
    public CreateUserQuotaResponse CreateUserQuota(CreateUserQuotaRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateUserQuota", CreateUserQuotaResponse.class);
    }

    /**
     *为客户端节点删除跨vpc子网访问能力
     * @param req DeleteCrossVpcSubnetSupportForClientNodeRequest
     * @return DeleteCrossVpcSubnetSupportForClientNodeResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCrossVpcSubnetSupportForClientNodeResponse DeleteCrossVpcSubnetSupportForClientNode(DeleteCrossVpcSubnetSupportForClientNodeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCrossVpcSubnetSupportForClientNode", DeleteCrossVpcSubnetSupportForClientNodeResponse.class);
    }

    /**
     *删除客户端集群
     * @param req DeleteCustomerClusterRequest
     * @return DeleteCustomerClusterResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCustomerClusterResponse DeleteCustomerCluster(DeleteCustomerClusterRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCustomerCluster", DeleteCustomerClusterResponse.class);
    }

    /**
     *删除文件系统
     * @param req DeleteFileSystemRequest
     * @return DeleteFileSystemResponse
     * @throws TencentCloudSDKException
     */
    public DeleteFileSystemResponse DeleteFileSystem(DeleteFileSystemRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteFileSystem", DeleteFileSystemResponse.class);
    }

    /**
     *删除Fileset
     * @param req DeleteFilesetRequest
     * @return DeleteFilesetResponse
     * @throws TencentCloudSDKException
     */
    public DeleteFilesetResponse DeleteFileset(DeleteFilesetRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteFileset", DeleteFilesetResponse.class);
    }

    /**
     *删除扫描规则
     * @param req DeletePolicyRuleRequest
     * @return DeletePolicyRuleResponse
     * @throws TencentCloudSDKException
     */
    public DeletePolicyRuleResponse DeletePolicyRule(DeletePolicyRuleRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeletePolicyRule", DeletePolicyRuleResponse.class);
    }

    /**
     *删除用户配额
     * @param req DeleteUserQuotaRequest
     * @return DeleteUserQuotaResponse
     * @throws TencentCloudSDKException
     */
    public DeleteUserQuotaResponse DeleteUserQuota(DeleteUserQuotaRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteUserQuota", DeleteUserQuotaResponse.class);
    }

    /**
     *列出集群中所有的客户端节点
     * @param req DescribeClientNodesRequest
     * @return DescribeClientNodesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeClientNodesResponse DescribeClientNodes(DescribeClientNodesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeClientNodes", DescribeClientNodesResponse.class);
    }

    /**
     *查询GooseFS集群客户端凭证
     * @param req DescribeClusterClientTokenRequest
     * @return DescribeClusterClientTokenResponse
     * @throws TencentCloudSDKException
     */
    public DescribeClusterClientTokenResponse DescribeClusterClientToken(DescribeClusterClientTokenRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeClusterClientToken", DescribeClusterClientTokenResponse.class);
    }

    /**
     *查询GooseFS集群角色凭证
     * @param req DescribeClusterRoleTokenRequest
     * @return DescribeClusterRoleTokenResponse
     * @throws TencentCloudSDKException
     */
    public DescribeClusterRoleTokenResponse DescribeClusterRoleToken(DescribeClusterRoleTokenRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeClusterRoleToken", DescribeClusterRoleTokenResponse.class);
    }

    /**
     *查询客户端集群
     * @param req DescribeCustomerClusterRequest
     * @return DescribeCustomerClusterResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCustomerClusterResponse DescribeCustomerCluster(DescribeCustomerClusterRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCustomerCluster", DescribeCustomerClusterResponse.class);
    }

    /**
     *获取数据流通任务实时状态，用作客户端控制
     * @param req DescribeDataRepositoryTaskStatusRequest
     * @return DescribeDataRepositoryTaskStatusResponse
     * @throws TencentCloudSDKException
     */
    public DescribeDataRepositoryTaskStatusResponse DescribeDataRepositoryTaskStatus(DescribeDataRepositoryTaskStatusRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeDataRepositoryTaskStatus", DescribeDataRepositoryTaskStatusResponse.class);
    }

    /**
     *列出所有的数据流通任务
     * @param req DescribeDataRepositoryTasksRequest
     * @return DescribeDataRepositoryTasksResponse
     * @throws TencentCloudSDKException
     */
    public DescribeDataRepositoryTasksResponse DescribeDataRepositoryTasks(DescribeDataRepositoryTasksRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeDataRepositoryTasks", DescribeDataRepositoryTasksResponse.class);
    }

    /**
     *罗列文件系统关联的Bucket映射
     * @param req DescribeFileSystemBucketsRequest
     * @return DescribeFileSystemBucketsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeFileSystemBucketsResponse DescribeFileSystemBuckets(DescribeFileSystemBucketsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeFileSystemBuckets", DescribeFileSystemBucketsResponse.class);
    }

    /**
     *列出所有的文件系统
     * @param req DescribeFileSystemsRequest
     * @return DescribeFileSystemsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeFileSystemsResponse DescribeFileSystems(DescribeFileSystemsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeFileSystems", DescribeFileSystemsResponse.class);
    }

    /**
     *查询Fileset通用配置
     * @param req DescribeFilesetGeneralConfigRequest
     * @return DescribeFilesetGeneralConfigResponse
     * @throws TencentCloudSDKException
     */
    public DescribeFilesetGeneralConfigResponse DescribeFilesetGeneralConfig(DescribeFilesetGeneralConfigRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeFilesetGeneralConfig", DescribeFilesetGeneralConfigResponse.class);
    }

    /**
     *查询Fileset列表
     * @param req DescribeFilesetsRequest
     * @return DescribeFilesetsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeFilesetsResponse DescribeFilesets(DescribeFilesetsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeFilesets", DescribeFilesetsResponse.class);
    }

    /**
     *查询单个预热任务执行情况。注意，该接口需要 GooseFS 集群版本 ≥ 1.5.1。
     * @param req DescribeLoadTaskRequest
     * @return DescribeLoadTaskResponse
     * @throws TencentCloudSDKException
     */
    public DescribeLoadTaskResponse DescribeLoadTask(DescribeLoadTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeLoadTask", DescribeLoadTaskResponse.class);
    }

    /**
     *列出所有的扫描规则
     * @param req DescribePolicyRuleRequest
     * @return DescribePolicyRuleResponse
     * @throws TencentCloudSDKException
     */
    public DescribePolicyRuleResponse DescribePolicyRule(DescribePolicyRuleRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribePolicyRule", DescribePolicyRuleResponse.class);
    }

    /**
     *列出指定扫描规则的执行记录
     * @param req DescribePolicyRuleExecuteRecordRequest
     * @return DescribePolicyRuleExecuteRecordResponse
     * @throws TencentCloudSDKException
     */
    public DescribePolicyRuleExecuteRecordResponse DescribePolicyRuleExecuteRecord(DescribePolicyRuleExecuteRecordRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribePolicyRuleExecuteRecord", DescribePolicyRuleExecuteRecordResponse.class);
    }

    /**
     *查询用户配额
     * @param req DescribeUserQuotaRequest
     * @return DescribeUserQuotaResponse
     * @throws TencentCloudSDKException
     */
    public DescribeUserQuotaResponse DescribeUserQuota(DescribeUserQuotaRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeUserQuota", DescribeUserQuotaResponse.class);
    }

    /**
     *解绑文件系统与Bucket的映射
     * @param req DetachFileSystemBucketRequest
     * @return DetachFileSystemBucketResponse
     * @throws TencentCloudSDKException
     */
    public DetachFileSystemBucketResponse DetachFileSystemBucket(DetachFileSystemBucketRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DetachFileSystemBucket", DetachFileSystemBucketResponse.class);
    }

    /**
     *禁用扫描任务
     * @param req DisablePolicyRuleRequest
     * @return DisablePolicyRuleResponse
     * @throws TencentCloudSDKException
     */
    public DisablePolicyRuleResponse DisablePolicyRule(DisablePolicyRuleRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DisablePolicyRule", DisablePolicyRuleResponse.class);
    }

    /**
     *启用扫描任务
     * @param req EnablePolicyRuleRequest
     * @return EnablePolicyRuleResponse
     * @throws TencentCloudSDKException
     */
    public EnablePolicyRuleResponse EnablePolicyRule(EnablePolicyRuleRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "EnablePolicyRule", EnablePolicyRuleResponse.class);
    }

    /**
     *扩展文件系统容量
     * @param req ExpandCapacityRequest
     * @return ExpandCapacityResponse
     * @throws TencentCloudSDKException
     */
    public ExpandCapacityResponse ExpandCapacity(ExpandCapacityRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ExpandCapacity", ExpandCapacityResponse.class);
    }

    /**
     *列出所有 GooseFS 集群
     * @param req ListClustersRequest
     * @return ListClustersResponse
     * @throws TencentCloudSDKException
     */
    public ListClustersResponse ListClusters(ListClustersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListClusters", ListClustersResponse.class);
    }

    /**
     *列出该集群下所有预热任务。注意，该接口需要 GooseFS 集群版本 ≥ 1.5.1。
     * @param req ListLoadTasksRequest
     * @return ListLoadTasksResponse
     * @throws TencentCloudSDKException
     */
    public ListLoadTasksResponse ListLoadTasks(ListLoadTasksRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListLoadTasks", ListLoadTasksResponse.class);
    }

    /**
     *修改数据流动带宽
     * @param req ModifyDataRepositoryBandwidthRequest
     * @return ModifyDataRepositoryBandwidthResponse
     * @throws TencentCloudSDKException
     */
    public ModifyDataRepositoryBandwidthResponse ModifyDataRepositoryBandwidth(ModifyDataRepositoryBandwidthRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyDataRepositoryBandwidth", ModifyDataRepositoryBandwidthResponse.class);
    }

    /**
     *修改数据流动任务状态，目前支持任务暂停/恢复
     * @param req ModifyDataRepositoryTaskStatusRequest
     * @return ModifyDataRepositoryTaskStatusResponse
     * @throws TencentCloudSDKException
     */
    public ModifyDataRepositoryTaskStatusResponse ModifyDataRepositoryTaskStatus(ModifyDataRepositoryTaskStatusRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyDataRepositoryTaskStatus", ModifyDataRepositoryTaskStatusResponse.class);
    }

    /**
     *客户端集群挂载存储集群
     * @param req MountMultipleStorageFileSystemRequest
     * @return MountMultipleStorageFileSystemResponse
     * @throws TencentCloudSDKException
     */
    public MountMultipleStorageFileSystemResponse MountMultipleStorageFileSystem(MountMultipleStorageFileSystemRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "MountMultipleStorageFileSystem", MountMultipleStorageFileSystemResponse.class);
    }

    /**
     *生成客户端的挂载命令
     * @param req QueryClientNodeMountCommandRequest
     * @return QueryClientNodeMountCommandResponse
     * @throws TencentCloudSDKException
     */
    public QueryClientNodeMountCommandResponse QueryClientNodeMountCommand(QueryClientNodeMountCommandRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "QueryClientNodeMountCommand", QueryClientNodeMountCommandResponse.class);
    }

    /**
     *查询客户端节点跨vpc子网访问能力
     * @param req QueryCrossVpcSubnetSupportForClientNodeRequest
     * @return QueryCrossVpcSubnetSupportForClientNodeResponse
     * @throws TencentCloudSDKException
     */
    public QueryCrossVpcSubnetSupportForClientNodeResponse QueryCrossVpcSubnetSupportForClientNode(QueryCrossVpcSubnetSupportForClientNodeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "QueryCrossVpcSubnetSupportForClientNode", QueryCrossVpcSubnetSupportForClientNodeResponse.class);
    }

    /**
     *查询数据流动带宽
     * @param req QueryDataRepositoryBandwidthRequest
     * @return QueryDataRepositoryBandwidthResponse
     * @throws TencentCloudSDKException
     */
    public QueryDataRepositoryBandwidthResponse QueryDataRepositoryBandwidth(QueryDataRepositoryBandwidthRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "QueryDataRepositoryBandwidth", QueryDataRepositoryBandwidthResponse.class);
    }

    /**
     *修改FIleset
     * @param req UpdateFilesetRequest
     * @return UpdateFilesetResponse
     * @throws TencentCloudSDKException
     */
    public UpdateFilesetResponse UpdateFileset(UpdateFilesetRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateFileset", UpdateFilesetResponse.class);
    }

    /**
     *修改Fileset通用配置
     * @param req UpdateFilesetGeneralConfigRequest
     * @return UpdateFilesetGeneralConfigResponse
     * @throws TencentCloudSDKException
     */
    public UpdateFilesetGeneralConfigResponse UpdateFilesetGeneralConfig(UpdateFilesetGeneralConfigRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateFilesetGeneralConfig", UpdateFilesetGeneralConfigResponse.class);
    }

    /**
     *变更已有 GooseFS 预热任务配置，仅任务状态为 waiting 时可调用该接口。注意，该接口需要 GooseFS 集群版本 ≥ 1.5.1。
     * @param req UpdateLoadTaskPriorityRequest
     * @return UpdateLoadTaskPriorityResponse
     * @throws TencentCloudSDKException
     */
    public UpdateLoadTaskPriorityResponse UpdateLoadTaskPriority(UpdateLoadTaskPriorityRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateLoadTaskPriority", UpdateLoadTaskPriorityResponse.class);
    }

    /**
     *修改用户配额
     * @param req UpdateUserQuotaRequest
     * @return UpdateUserQuotaResponse
     * @throws TencentCloudSDKException
     */
    public UpdateUserQuotaResponse UpdateUserQuota(UpdateUserQuotaRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateUserQuota", UpdateUserQuotaResponse.class);
    }

}
