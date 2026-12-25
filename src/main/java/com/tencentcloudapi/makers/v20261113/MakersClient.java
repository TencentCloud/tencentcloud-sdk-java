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
package com.tencentcloudapi.makers.v20261113;

import java.lang.reflect.Type;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.tencentcloudapi.common.exception.TencentCloudSDKException;
import com.tencentcloudapi.common.AbstractClient;
import com.tencentcloudapi.common.profile.ClientProfile;
import com.tencentcloudapi.common.JsonResponseModel;
import com.tencentcloudapi.common.Credential;
import com.tencentcloudapi.makers.v20261113.models.*;

public class MakersClient extends AbstractClient{
    private static String endpoint = "makers.tencentcloudapi.com";
    private static String service = "makers";
    private static String version = "2026-11-13";

    public MakersClient(Credential credential, String region) {
        this(credential, region, new ClientProfile());
    }

    public MakersClient(Credential credential, String region, ClientProfile profile) {
        super(MakersClient.endpoint, MakersClient.version, credential, region, profile);
    }

    /**
     *把 READY 的库绑到同站点项目。下次部署按别名注入 {Alias}_URL、{Alias}_PUBLISHABLE_KEY、{Alias}_SECRET_KEY。别名缺省 MY_PG。
     * @param req BindDatabaseRequest
     * @return BindDatabaseResponse
     * @throws TencentCloudSDKException
     */
    public BindDatabaseResponse BindDatabase(BindDatabaseRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "BindDatabase", BindDatabaseResponse.class);
    }

    /**
     *将当前账号和站点下的新 KV 命名空间按变量名绑定到同站点的存活项目；不接受旧 KV 命名空间。成功时无业务返回字段。
     * @param req BindKVNamespaceToProjectRequest
     * @return BindKVNamespaceToProjectResponse
     * @throws TencentCloudSDKException
     */
    public BindKVNamespaceToProjectResponse BindKVNamespaceToProject(BindKVNamespaceToProjectRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "BindKVNamespaceToProject", BindKVNamespaceToProjectResponse.class);
    }

    /**
     *封禁或解封当前账号指定站点下的项目及域名。Status 支持 Ban或Normal。
     * @param req BlockProjectRequest
     * @return BlockProjectResponse
     * @throws TencentCloudSDKException
     */
    public BlockProjectResponse BlockProject(BlockProjectRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "BlockProject", BlockProjectResponse.class);
    }

    /**
     *取消 Pending 或 Process 状态的部署。
     * @param req CancelDeploymentRequest
     * @return CancelDeploymentResponse
     * @throws TencentCloudSDKException
     */
    public CancelDeploymentResponse CancelDeployment(CancelDeploymentRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CancelDeployment", CancelDeploymentResponse.class);
    }

    /**
     *创建平台托管 PostgreSQL。同步完成，成功时 Status 为 READY。库地域用 DatabaseRegion，不能用公共参数 Region。可选在就绪后绑定到项目。
     * @param req CreateDatabaseRequest
     * @return CreateDatabaseResponse
     * @throws TencentCloudSDKException
     */
    public CreateDatabaseResponse CreateDatabase(CreateDatabaseRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateDatabase", CreateDatabaseResponse.class);
    }

    /**
     *创建部署。上传制品时 ViaMeta 和 Provider 传 Upload，TempBucketPath 传已上传对象的路径。
     * @param req CreateDeploymentRequest
     * @return CreateDeploymentResponse
     * @throws TencentCloudSDKException
     */
    public CreateDeploymentResponse CreateDeployment(CreateDeploymentRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateDeployment", CreateDeploymentResponse.class);
    }

    /**
     *为项目创建自定义环境（Custom 类型）。可指定环境标识 Slug、关联 Git 分支、自动部署开关及环境专属环境变量。自定义环境数量受站点套餐限制，免费版不支持；分支规则不能与项目内其他环境重叠。
     * @param req CreateEnvironmentRequest
     * @return CreateEnvironmentResponse
     * @throws TencentCloudSDKException
     */
    public CreateEnvironmentResponse CreateEnvironment(CreateEnvironmentRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateEnvironment", CreateEnvironmentResponse.class);
    }

    /**
     *在站点下创建事件订阅，项目部署、项目变更、域名变更等事件发生时按通知方式推送。每个站点每种通知方式只能创建一个订阅。Webhook 方式需提供推送地址，推送时通过 WebhookToken 供接收方校验来源，未指定时自动生成。
     * @param req CreateEventSubscriptionsRequest
     * @return CreateEventSubscriptionsResponse
     * @throws TencentCloudSDKException
     */
    public CreateEventSubscriptionsResponse CreateEventSubscriptions(CreateEventSubscriptionsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateEventSubscriptions", CreateEventSubscriptionsResponse.class);
    }

    /**
     *在显式指定的站点创建新 KV 命名空间，返回其 NamespaceId；创建时不可传入 NamespaceId。
     * @param req CreateKVNamespaceRequest
     * @return CreateKVNamespaceResponse
     * @throws TencentCloudSDKException
     */
    public CreateKVNamespaceResponse CreateKVNamespace(CreateKVNamespaceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateKVNamespace", CreateKVNamespaceResponse.class);
    }

    /**
     *创建项目。上传制品时 Provider 传 Upload，Channel 传 Custom。
     * @param req CreateProjectRequest
     * @return CreateProjectResponse
     * @throws TencentCloudSDKException
     */
    public CreateProjectResponse CreateProject(CreateProjectRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateProject", CreateProjectResponse.class);
    }

    /**
     *为租户签发子 API Token（Type 为 tenant）。子 Token 只能访问 TenantId 相同的项目。同一租户只有一个子 Token，再次签发会按新的 Expired 续期并返回同一个 Token。可用 DeleteTokens 接口按 TenantId 删除。
     * @param req CreateTenantTokenRequest
     * @return CreateTenantTokenResponse
     * @throws TencentCloudSDKException
     */
    public CreateTenantTokenResponse CreateTenantToken(CreateTenantTokenRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateTenantToken", CreateTenantTokenResponse.class);
    }

    /**
     *把一个自定义域名绑到项目的指定环境。
     * @param req CreateZoneCustomDomainRequest
     * @return CreateZoneCustomDomainResponse
     * @throws TencentCloudSDKException
     */
    public CreateZoneCustomDomainResponse CreateZoneCustomDomain(CreateZoneCustomDomainRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateZoneCustomDomain", CreateZoneCustomDomainResponse.class);
    }

    /**
     *删除平台托管 PostgreSQL。已经是 DELETED 时直接成功。MIGRATING 时拒绝。
     * @param req DeleteDatabaseRequest
     * @return DeleteDatabaseResponse
     * @throws TencentCloudSDKException
     */
    public DeleteDatabaseResponse DeleteDatabase(DeleteDatabaseRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteDatabase", DeleteDatabaseResponse.class);
    }

    /**
     *删除项目的自定义环境，内置环境（Production、Preview）不可删除。删除后该环境下的部署记录归入 Preview 环境；仅作用于该环境的环境变量被删除，多环境共享的变量仅移除该环境作用域。
     * @param req DeleteEnvironmentRequest
     * @return DeleteEnvironmentResponse
     * @throws TencentCloudSDKException
     */
    public DeleteEnvironmentResponse DeleteEnvironment(DeleteEnvironmentRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteEnvironment", DeleteEnvironmentResponse.class);
    }

    /**
     *批量删除站点下的事件订阅，单次最多 100 个，重复 ID 自动去重。任一订阅不存在或不属于该站点时整批不删除并返回错误。
     * @param req DeleteEventSubscriptionsRequest
     * @return DeleteEventSubscriptionsResponse
     * @throws TencentCloudSDKException
     */
    public DeleteEventSubscriptionsResponse DeleteEventSubscriptions(DeleteEventSubscriptionsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteEventSubscriptions", DeleteEventSubscriptionsResponse.class);
    }

    /**
     *删除指定站点内已无项目绑定的新 KV 命名空间。仍被任何项目绑定时返回 ResourceInUse.KVNamespaceBound，须先解除全部绑定；不支持 Force 参数，不级联解绑。命名空间不存在时返回错误，不按删除成功处理。成功时无业务返回字段。
     * @param req DeleteKVNamespaceRequest
     * @return DeleteKVNamespaceResponse
     * @throws TencentCloudSDKException
     */
    public DeleteKVNamespaceResponse DeleteKVNamespace(DeleteKVNamespaceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteKVNamespace", DeleteKVNamespaceResponse.class);
    }

    /**
     *按完整键名删除单条记录，成功时无业务返回字段。已确认键不存在也视为成功；命名空间不存在、无权限或服务出错不视为成功。
     * @param req DeleteKVRecordRequest
     * @return DeleteKVRecordResponse
     * @throws TencentCloudSDKException
     */
    public DeleteKVRecordResponse DeleteKVRecord(DeleteKVRecordRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteKVRecord", DeleteKVRecordResponse.class);
    }

    /**
     *删除平台请求中间件
     * @param req DeletePlatformMiddlewareRequest
     * @return DeletePlatformMiddlewareResponse
     * @throws TencentCloudSDKException
     */
    public DeletePlatformMiddlewareResponse DeletePlatformMiddleware(DeletePlatformMiddlewareRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeletePlatformMiddleware", DeletePlatformMiddlewareResponse.class);
    }

    /**
     *删除项目。进行中的构建会阻止删除。
     * @param req DeleteProjectRequest
     * @return DeleteProjectResponse
     * @throws TencentCloudSDKException
     */
    public DeleteProjectResponse DeleteProject(DeleteProjectRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteProject", DeleteProjectResponse.class);
    }

    /**
     *按域名解绑项目的自定义域名。
     * @param req DeleteProjectCustomDomainsRequest
     * @return DeleteProjectCustomDomainsResponse
     * @throws TencentCloudSDKException
     */
    public DeleteProjectCustomDomainsResponse DeleteProjectCustomDomains(DeleteProjectCustomDomainsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteProjectCustomDomains", DeleteProjectCustomDomainsResponse.class);
    }

    /**
     *按 EnvVars 删除环境变量。按 Id 或 Key 匹配。Value 必填但不参与匹配，可传任意值。
     * @param req DeleteProjectEnvsRequest
     * @return DeleteProjectEnvsResponse
     * @throws TencentCloudSDKException
     */
    public DeleteProjectEnvsResponse DeleteProjectEnvs(DeleteProjectEnvsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteProjectEnvs", DeleteProjectEnvsResponse.class);
    }

    /**
     *按 TokenId 删除 API Token，或按 TenantId 作废该租户下的全部子 Token。TokenIds、TenantId 至少传一个。没有匹配的 Token 时返回 FailedOperation。
     * @param req DeleteTokensRequest
     * @return DeleteTokensResponse
     * @throws TencentCloudSDKException
     */
    public DeleteTokensResponse DeleteTokens(DeleteTokensRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteTokens", DeleteTokensResponse.class);
    }

    /**
     *查询站点维度 Agent 调用、模型调用、错误率、平均耗时、Token 消耗 KPI 概览、时序图表及按项目分页明细。
     * @param req DescribeAgentMetricsByZoneRequest
     * @return DescribeAgentMetricsByZoneResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAgentMetricsByZoneResponse DescribeAgentMetricsByZone(DescribeAgentMetricsByZoneRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAgentMetricsByZone", DescribeAgentMetricsByZoneResponse.class);
    }

    /**
     *查询站点或指定项目下 Blob 的读写请求次数、上下行流量时序以及存储容量快照曲线。
     * @param req DescribeBlobStatsRequest
     * @return DescribeBlobStatsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeBlobStatsResponse DescribeBlobStats(DescribeBlobStatsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeBlobStats", DescribeBlobStatsResponse.class);
    }

    /**
     *查询云函数或 Agent 的调用次数、执行时长、内存占用、资源使用量、状态码分布、错误率与路径 Top 时序数据。
     * @param req DescribeCloudFunctionMetricsRequest
     * @return DescribeCloudFunctionMetricsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudFunctionMetricsResponse DescribeCloudFunctionMetrics(DescribeCloudFunctionMetricsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudFunctionMetrics", DescribeCloudFunctionMetricsResponse.class);
    }

    /**
     *查询指定时间范围内站点下各项目的云函数或 Agent 请求总数，按请求数倒序返回最多 1000 个项目。
     * @param req DescribeCloudFunctionProjectRequestCountRequest
     * @return DescribeCloudFunctionProjectRequestCountResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudFunctionProjectRequestCountResponse DescribeCloudFunctionProjectRequestCount(DescribeCloudFunctionProjectRequestCountRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudFunctionProjectRequestCount", DescribeCloudFunctionProjectRequestCountResponse.class);
    }

    /**
     *获取上传制品用的 COS 桶、地域、目标路径和临时密钥。
     * @param req DescribeCosTempTokenRequest
     * @return DescribeCosTempTokenResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCosTempTokenResponse DescribeCosTempToken(DescribeCosTempTokenRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCosTempToken", DescribeCosTempTokenResponse.class);
    }

    /**
     *列出某库已绑定的项目，按绑定时间降序。
     * @param req DescribeDatabaseBindingsRequest
     * @return DescribeDatabaseBindingsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeDatabaseBindingsResponse DescribeDatabaseBindings(DescribeDatabaseBindingsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeDatabaseBindings", DescribeDatabaseBindingsResponse.class);
    }

    /**
     *查询单个平台托管 PostgreSQL。不存在或不属于当前账号时返回 InvalidParameter。
     * @param req DescribeDatabaseDetailRequest
     * @return DescribeDatabaseDetailResponse
     * @throws TencentCloudSDKException
     */
    public DescribeDatabaseDetailResponse DescribeDatabaseDetail(DescribeDatabaseDetailRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeDatabaseDetail", DescribeDatabaseDetailResponse.class);
    }

    /**
     *列出 public 下的表和视图。库必须 READY。
     * @param req DescribeDatabaseObjectsRequest
     * @return DescribeDatabaseObjectsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeDatabaseObjectsResponse DescribeDatabaseObjects(DescribeDatabaseObjectsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeDatabaseObjects", DescribeDatabaseObjectsResponse.class);
    }

    /**
     *查询账号库数配额。Used 按 AppId 统计未删除的库。Limit 由入参 Plan 决定，缺省 plan-free。
     * @param req DescribeDatabaseQuotaRequest
     * @return DescribeDatabaseQuotaResponse
     * @throws TencentCloudSDKException
     */
    public DescribeDatabaseQuotaResponse DescribeDatabaseQuota(DescribeDatabaseQuotaRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeDatabaseQuota", DescribeDatabaseQuotaResponse.class);
    }

    /**
     *列出该 AppId 下未删除的库，按创建时间降序。不传 PageSize 时返回全部。
     * @param req DescribeDatabasesRequest
     * @return DescribeDatabasesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeDatabasesResponse DescribeDatabases(DescribeDatabasesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeDatabases", DescribeDatabasesResponse.class);
    }

    /**
     *返回构建日志的访问地址。
     * @param req DescribeDeploymentLogRequest
     * @return DescribeDeploymentLogResponse
     * @throws TencentCloudSDKException
     */
    public DescribeDeploymentLogResponse DescribeDeploymentLog(DescribeDeploymentLogRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeDeploymentLog", DescribeDeploymentLogResponse.class);
    }

    /**
     *查询项目的部署记录。
     * @param req DescribeDeploymentsRequest
     * @return DescribeDeploymentsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeDeploymentsResponse DescribeDeployments(DescribeDeploymentsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeDeployments", DescribeDeploymentsResponse.class);
    }

    /**
     *查询项目下的环境，含内置 Production、Preview 和自定义环境。
     * @param req DescribeEnvironmentsRequest
     * @return DescribeEnvironmentsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeEnvironmentsResponse DescribeEnvironments(DescribeEnvironmentsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeEnvironments", DescribeEnvironmentsResponse.class);
    }

    /**
     *分页查询站点下的事件订阅，支持按项目、事件类型、通知方式和启用状态筛选，按订阅 ID 升序返回。
     * @param req DescribeEventSubscriptionsRequest
     * @return DescribeEventSubscriptionsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeEventSubscriptionsResponse DescribeEventSubscriptions(DescribeEventSubscriptionsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeEventSubscriptions", DescribeEventSubscriptionsResponse.class);
    }

    /**
     *查询当前账号在指定站点的新 KV 项目绑定。省略所有过滤条件时列出本站新 KV 的绑定；同时传入 NamespaceId 和 ProjectId 时取交集。按 ProjectId 查询时，项目校验可能返回 ResourceNotFound。
     * @param req DescribeKVBindingsRequest
     * @return DescribeKVBindingsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeKVBindingsResponse DescribeKVBindings(DescribeKVBindingsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeKVBindings", DescribeKVBindingsResponse.class);
    }

    /**
     *在指定命名空间内分页列出键名，可按前缀过滤；不返回值。NextCursor 为空字符串时停止翻页。
     * @param req DescribeKVKeysRequest
     * @return DescribeKVKeysResponse
     * @throws TencentCloudSDKException
     */
    public DescribeKVKeysResponse DescribeKVKeys(DescribeKVKeysRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeKVKeys", DescribeKVKeysResponse.class);
    }

    /**
     *查询当前账号在指定站点的新 KV 命名空间。省略所有过滤条件时列出本站新 KV；同时传入 NamespaceId 和 Name 时取交集，Name 精确相等，不支持 LIKE 模糊匹配。
     * @param req DescribeKVNamespacesRequest
     * @return DescribeKVNamespacesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeKVNamespacesResponse DescribeKVNamespaces(DescribeKVNamespacesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeKVNamespaces", DescribeKVNamespacesResponse.class);
    }

    /**
     *按完整键名读取单条记录。仅确认键不存在时返回 Found=false、Value=null；无权限、命名空间不存在或服务出错均不算缺键。
     * @param req DescribeKVRecordRequest
     * @return DescribeKVRecordResponse
     * @throws TencentCloudSDKException
     */
    public DescribeKVRecordResponse DescribeKVRecord(DescribeKVRecordRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeKVRecord", DescribeKVRecordResponse.class);
    }

    /**
     *查询平台请求中间件。
     * @param req DescribePlatformMiddlewareRequest
     * @return DescribePlatformMiddlewareResponse
     * @throws TencentCloudSDKException
     */
    public DescribePlatformMiddlewareResponse DescribePlatformMiddleware(DescribePlatformMiddlewareRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribePlatformMiddleware", DescribePlatformMiddlewareResponse.class);
    }

    /**
     *查询平台中间件上传Token。
     * @param req DescribePlatformMiddlewareTokenRequest
     * @return DescribePlatformMiddlewareTokenResponse
     * @throws TencentCloudSDKException
     */
    public DescribePlatformMiddlewareTokenResponse DescribePlatformMiddlewareToken(DescribePlatformMiddlewareTokenRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribePlatformMiddlewareToken", DescribePlatformMiddlewareTokenResponse.class);
    }

    /**
     *列出某项目已绑定的库，按绑定时间降序。已删除的库不出现。
     * @param req DescribeProjectDatabasesRequest
     * @return DescribeProjectDatabasesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeProjectDatabasesResponse DescribeProjectDatabases(DescribeProjectDatabasesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeProjectDatabases", DescribeProjectDatabasesResponse.class);
    }

    /**
     *查询项目环境变量。不传 Env 时返回全部作用域。
     * @param req DescribeProjectEnvsRequest
     * @return DescribeProjectEnvsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeProjectEnvsResponse DescribeProjectEnvs(DescribeProjectEnvsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeProjectEnvs", DescribeProjectEnvsResponse.class);
    }

    /**
     *分页查询站点下的项目。Offset 是页码偏移，后端按 Offset * Limit 跳过。
     * @param req DescribeProjectsRequest
     * @return DescribeProjectsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeProjectsResponse DescribeProjects(DescribeProjectsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeProjects", DescribeProjectsResponse.class);
    }

    /**
     *查询站点或项目下边缘函数的执行次数、CPU 耗时、挂钟耗时及分位时序数据。
     * @param req DescribeTimingFunctionAnalysisDataRequest
     * @return DescribeTimingFunctionAnalysisDataResponse
     * @throws TencentCloudSDKException
     */
    public DescribeTimingFunctionAnalysisDataResponse DescribeTimingFunctionAnalysisData(DescribeTimingFunctionAnalysisDataRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeTimingFunctionAnalysisData", DescribeTimingFunctionAnalysisDataResponse.class);
    }

    /**
     *查询站点或项目下边缘函数总请求数、执行成功数与执行异常数三条时序曲线。
     * @param req DescribeTimingFunctionRequestCountDataRequest
     * @return DescribeTimingFunctionRequestCountDataResponse
     * @throws TencentCloudSDKException
     */
    public DescribeTimingFunctionRequestCountDataResponse DescribeTimingFunctionRequestCountData(DescribeTimingFunctionRequestCountDataRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeTimingFunctionRequestCountData", DescribeTimingFunctionRequestCountDataResponse.class);
    }

    /**
     *查询站点或指定项目下 1XX、2XX、3XX、4XX、5XX 五类 L7 状态码请求数时序曲线。
     * @param req DescribeTimingL7StatusCategoryDataRequest
     * @return DescribeTimingL7StatusCategoryDataResponse
     * @throws TencentCloudSDKException
     */
    public DescribeTimingL7StatusCategoryDataResponse DescribeTimingL7StatusCategoryData(DescribeTimingL7StatusCategoryDataRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeTimingL7StatusCategoryData", DescribeTimingL7StatusCategoryDataResponse.class);
    }

    /**
     *查询项目在站点下的自定义域名和预设域名。
     * @param req DescribeZoneCustomDomainsRequest
     * @return DescribeZoneCustomDomainsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeZoneCustomDomainsResponse DescribeZoneCustomDomains(DescribeZoneCustomDomainsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeZoneCustomDomains", DescribeZoneCustomDomainsResponse.class);
    }

    /**
     *查询 Makers 站点级 L7 访问时序数据（流量、请求数、带宽），后台自动合并泛域名与非泛域名用量。
     * @param req DescribeZoneL7AnalysisDataRequest
     * @return DescribeZoneL7AnalysisDataResponse
     * @throws TencentCloudSDKException
     */
    public DescribeZoneL7AnalysisDataResponse DescribeZoneL7AnalysisData(DescribeZoneL7AnalysisDataRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeZoneL7AnalysisData", DescribeZoneL7AnalysisDataResponse.class);
    }

    /**
     *通过客户本身的 admin 账号来执行 PostgreSQL 数据库的管理操作。
     * @param req ExecuteDatabaseStatementRequest
     * @return ExecuteDatabaseStatementResponse
     * @throws TencentCloudSDKException
     */
    public ExecuteDatabaseStatementResponse ExecuteDatabaseStatement(ExecuteDatabaseStatementRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ExecuteDatabaseStatement", ExecuteDatabaseStatementResponse.class);
    }

    /**
     *修改已有绑定的别名。别名不变时直接成功。没有这条绑定返回 ResourceNotFound。
     * @param req ModifyDatabaseBindingRequest
     * @return ModifyDatabaseBindingResponse
     * @throws TencentCloudSDKException
     */
    public ModifyDatabaseBindingResponse ModifyDatabaseBinding(ModifyDatabaseBindingRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyDatabaseBinding", ModifyDatabaseBindingResponse.class);
    }

    /**
     *修改项目环境的名称、关联分支、自动部署开关或环境专属环境变量，通过 ProjectId + Slug 定位环境，Slug 不可修改。内置环境（Production、Preview）不允许修改名称；Production 始终自动部署，AutoDeploy 对其不生效。传入 EnvVars 时全量替换该环境下可见的环境变量。
     * @param req ModifyEnvironmentRequest
     * @return ModifyEnvironmentResponse
     * @throws TencentCloudSDKException
     */
    public ModifyEnvironmentResponse ModifyEnvironment(ModifyEnvironmentRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyEnvironment", ModifyEnvironmentResponse.class);
    }

    /**
     *修改站点下已有事件订阅的项目范围、事件类型、推送地址、鉴权 Token 或启用状态，通过 SubscriptionId 定位订阅，通知方式不可修改。未传入的字段保持不变，ProjectIds、EventTypes 传入即整体替换；至少需要传入一个可修改字段。
     * @param req ModifyEventSubscriptionsRequest
     * @return ModifyEventSubscriptionsResponse
     * @throws TencentCloudSDKException
     */
    public ModifyEventSubscriptionsResponse ModifyEventSubscriptions(ModifyEventSubscriptionsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyEventSubscriptions", ModifyEventSubscriptionsResponse.class);
    }

    /**
     *修改平台请求中间件。
此接口无法直接上传文件或上传代码内容，正确步骤如下：

1. 先使用DescribePlatformMiddlewareToken查询腾讯云COS临时秘钥
2. 使用第一步的临时秘钥将中间件内容传至平台COS桶。
3. 调用此接口传入DescribePlatformMiddlewareToken返回的SourceKey和FileName。

否则此接口会报错。
     * @param req ModifyPlatformMiddlewareRequest
     * @return ModifyPlatformMiddlewareResponse
     * @throws TencentCloudSDKException
     */
    public ModifyPlatformMiddlewareResponse ModifyPlatformMiddleware(ModifyPlatformMiddlewareRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyPlatformMiddleware", ModifyPlatformMiddlewareResponse.class);
    }

    /**
     *修改项目名称和构建配置。未传的字段保持原值。
     * @param req ModifyProjectRequest
     * @return ModifyProjectResponse
     * @throws TencentCloudSDKException
     */
    public ModifyProjectResponse ModifyProject(ModifyProjectRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyProject", ModifyProjectResponse.class);
    }

    /**
     *按传入的 EnvVars 写入环境变量。
     * @param req ModifyProjectEnvsRequest
     * @return ModifyProjectEnvsResponse
     * @throws TencentCloudSDKException
     */
    public ModifyProjectEnvsResponse ModifyProjectEnvs(ModifyProjectEnvsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyProjectEnvs", ModifyProjectEnvsResponse.class);
    }

    /**
     *把已绑定的自定义域名切到另一个环境。
     * @param req ModifyZoneCustomDomainEnvRequest
     * @return ModifyZoneCustomDomainEnvResponse
     * @throws TencentCloudSDKException
     */
    public ModifyZoneCustomDomainEnvResponse ModifyZoneCustomDomainEnv(ModifyZoneCustomDomainEnvRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyZoneCustomDomainEnv", ModifyZoneCustomDomainEnvResponse.class);
    }

    /**
     *写入单条文本记录；键已存在时覆盖其值。不支持设置过期时间。存储容量限制只阻止写入；同时达到写操作配额时优先返回 LimitExceeded.CreateKvStorageQuotaExceeded。成功时无业务返回字段。
     * @param req PutKVRecordRequest
     * @return PutKVRecordResponse
     * @throws TencentCloudSDKException
     */
    public PutKVRecordResponse PutKVRecord(PutKVRecordRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "PutKVRecord", PutKVRecordResponse.class);
    }

    /**
     *下发 Data API 的 pk_、sk_ 和地址。库必须 READY。Scope 只接受 authenticator。不返回数据库密码。
     * @param req RevealDatabaseCredentialRequest
     * @return RevealDatabaseCredentialResponse
     * @throws TencentCloudSDKException
     */
    public RevealDatabaseCredentialResponse RevealDatabaseCredential(RevealDatabaseCredentialRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RevealDatabaseCredential", RevealDatabaseCredentialResponse.class);
    }

    /**
     *把生产环境切到指定的历史部署：预设域名和 Production 自定义域名指向它，并设为当前生产版本。只能切到 Env 为 Production 且 Status 为 Success 的部署，否则返回 ResourceNotFound。
     * @param req RevertDeploymentRequest
     * @return RevertDeploymentResponse
     * @throws TencentCloudSDKException
     */
    public RevertDeploymentResponse RevertDeployment(RevertDeploymentRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RevertDeployment", RevertDeploymentResponse.class);
    }

    /**
     *更新密钥信息 PUBLISHABLE_KEY ，SECRET_KEY，更新后旧密钥立即失效。项目需要重新部署才能更新到新的密钥，过程中访问会中断。
     * @param req RotateDatabaseCredentialRequest
     * @return RotateDatabaseCredentialResponse
     * @throws TencentCloudSDKException
     */
    public RotateDatabaseCredentialResponse RotateDatabaseCredential(RotateDatabaseCredentialRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RotateDatabaseCredential", RotateDatabaseCredentialResponse.class);
    }

    /**
     *删除一条数据库和项目的绑定。不删库、不删项目。没有这条绑定返回 ResourceNotFound。
     * @param req UnbindDatabaseRequest
     * @return UnbindDatabaseResponse
     * @throws TencentCloudSDKException
     */
    public UnbindDatabaseResponse UnbindDatabase(UnbindDatabaseRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UnbindDatabase", UnbindDatabaseResponse.class);
    }

    /**
     *解除指定站点内新 KV 命名空间与项目的绑定。两者均仍有效时，即使绑定已不存在，重复解绑也成功；项目校验可能返回 ResourceNotFound。解绑只修改管理面配置，不会实时撤销已部署版本的访问权；原部署需重新部署或刷新相关配置后才生效。成功时无业务返回字段。
     * @param req UnbindKVNamespaceFromProjectRequest
     * @return UnbindKVNamespaceFromProjectResponse
     * @throws TencentCloudSDKException
     */
    public UnbindKVNamespaceFromProjectResponse UnbindKVNamespaceFromProject(UnbindKVNamespaceFromProjectRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UnbindKVNamespaceFromProject", UnbindKVNamespaceFromProjectResponse.class);
    }

}
