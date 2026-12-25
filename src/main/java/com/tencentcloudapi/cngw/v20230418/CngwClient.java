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
package com.tencentcloudapi.cngw.v20230418;

import java.lang.reflect.Type;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.tencentcloudapi.common.exception.TencentCloudSDKException;
import com.tencentcloudapi.common.AbstractClient;
import com.tencentcloudapi.common.profile.ClientProfile;
import com.tencentcloudapi.common.JsonResponseModel;
import com.tencentcloudapi.common.Credential;
import com.tencentcloudapi.cngw.v20230418.models.*;

public class CngwClient extends AbstractClient{
    private static String endpoint = "cngw.tencentcloudapi.com";
    private static String service = "cngw";
    private static String version = "2023-04-18";

    public CngwClient(Credential credential, String region) {
        this(credential, region, new ClientProfile());
    }

    public CngwClient(Credential credential, String region, ClientProfile profile) {
        super(CngwClient.endpoint, CngwClient.version, credential, region, profile);
    }

    /**
     *批量授权指定消费者可访问的资源列表
     * @param req AddAIGWAuthResourceToConsumerRequest
     * @return AddAIGWAuthResourceToConsumerResponse
     * @throws TencentCloudSDKException
     */
    public AddAIGWAuthResourceToConsumerResponse AddAIGWAuthResourceToConsumer(AddAIGWAuthResourceToConsumerRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "AddAIGWAuthResourceToConsumer", AddAIGWAuthResourceToConsumerResponse.class);
    }

    /**
     *将消费者（Consumer）授权到指定资源，实现消费者维度认证。
     * @param req AddAIGWConsumerAuthToResourceRequest
     * @return AddAIGWConsumerAuthToResourceResponse
     * @throws TencentCloudSDKException
     */
    public AddAIGWConsumerAuthToResourceResponse AddAIGWConsumerAuthToResource(AddAIGWConsumerAuthToResourceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "AddAIGWConsumerAuthToResource", AddAIGWConsumerAuthToResourceResponse.class);
    }

    /**
     *消费者组添加授权资源
     * @param req AddCloudNativeAPIGatewayAuthResourceToConsumerGroupRequest
     * @return AddCloudNativeAPIGatewayAuthResourceToConsumerGroupResponse
     * @throws TencentCloudSDKException
     */
    public AddCloudNativeAPIGatewayAuthResourceToConsumerGroupResponse AddCloudNativeAPIGatewayAuthResourceToConsumerGroup(AddCloudNativeAPIGatewayAuthResourceToConsumerGroupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "AddCloudNativeAPIGatewayAuthResourceToConsumerGroup", AddCloudNativeAPIGatewayAuthResourceToConsumerGroupResponse.class);
    }

    /**
     *为资源（模型 API / MCP Server）添加消费者组授权。
     * @param req AddCloudNativeAPIGatewayConsumerGroupAuthRequest
     * @return AddCloudNativeAPIGatewayConsumerGroupAuthResponse
     * @throws TencentCloudSDKException
     */
    public AddCloudNativeAPIGatewayConsumerGroupAuthResponse AddCloudNativeAPIGatewayConsumerGroupAuth(AddCloudNativeAPIGatewayConsumerGroupAuthRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "AddCloudNativeAPIGatewayConsumerGroupAuth", AddCloudNativeAPIGatewayConsumerGroupAuthResponse.class);
    }

    /**
     *将消费者添加到消费者组。
     * @param req AddCloudNativeAPIGatewayConsumerInGroupRequest
     * @return AddCloudNativeAPIGatewayConsumerInGroupResponse
     * @throws TencentCloudSDKException
     */
    public AddCloudNativeAPIGatewayConsumerInGroupResponse AddCloudNativeAPIGatewayConsumerInGroup(AddCloudNativeAPIGatewayConsumerInGroupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "AddCloudNativeAPIGatewayConsumerInGroup", AddCloudNativeAPIGatewayConsumerInGroupResponse.class);
    }

    /**
     *添加Tools到MCP Tool分组
     * @param req AddCloudNativeAPIGatewayToolsToMCPToolGroupRequest
     * @return AddCloudNativeAPIGatewayToolsToMCPToolGroupResponse
     * @throws TencentCloudSDKException
     */
    public AddCloudNativeAPIGatewayToolsToMCPToolGroupResponse AddCloudNativeAPIGatewayToolsToMCPToolGroup(AddCloudNativeAPIGatewayToolsToMCPToolGroupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "AddCloudNativeAPIGatewayToolsToMCPToolGroup", AddCloudNativeAPIGatewayToolsToMCPToolGroupResponse.class);
    }

    /**
     *创建 模型API 缓存策略
     * @param req ApplyCloudNativeAPIGatewayLLMCacheRequest
     * @return ApplyCloudNativeAPIGatewayLLMCacheResponse
     * @throws TencentCloudSDKException
     */
    public ApplyCloudNativeAPIGatewayLLMCacheResponse ApplyCloudNativeAPIGatewayLLMCache(ApplyCloudNativeAPIGatewayLLMCacheRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ApplyCloudNativeAPIGatewayLLMCache", ApplyCloudNativeAPIGatewayLLMCacheResponse.class);
    }

    /**
     *添加密钥与资源的引用关系接口
【消费者批量自动分配 API Key｜修改：内部并发/配额逻辑，字段不变】ResourceType=Consumer 时与批量预留共用实例写锁，单消费者绑定配额使用当前锁定读。仍按原 SecretKeyId、ResourceIds 绑定；消费者目标最多一个，单密钥不能同时绑定多个消费者，成功仍返回 Result=true。此入口不新增 OperationDenied.BatchKeyPending；该错误属于下述四个变更入口的保护逻辑。
【消费者 API Key 有效期 v1.0.7】禁止绑定已过期的私有消费者 ApiKey；锁内重读并校验最新期限与权限，凭证创建/重建携带最新截止时间。绑定不重置明文展示机会；KMS 期限支持受服务端同步能力限制。
     * @param req BindCloudNativeAPIGatewaySecretKeyRequest
     * @return BindCloudNativeAPIGatewaySecretKeyResponse
     * @throws TencentCloudSDKException
     */
    public BindCloudNativeAPIGatewaySecretKeyResponse BindCloudNativeAPIGatewaySecretKey(BindCloudNativeAPIGatewaySecretKeyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "BindCloudNativeAPIGatewaySecretKey", BindCloudNativeAPIGatewaySecretKeyResponse.class);
    }

    /**
     *检查AI网关配额是否冲突

支持 ConsumerGroup。只检查同网关、同资源、同配额类型和同周期的规则是否已存在，停用规则也占用组合；Result=true 表示冲突，不检查上下级分配预算。
     * @param req CheckCloudNativeAPIGatewayAIQuotaConflictRequest
     * @return CheckCloudNativeAPIGatewayAIQuotaConflictResponse
     * @throws TencentCloudSDKException
     */
    public CheckCloudNativeAPIGatewayAIQuotaConflictResponse CheckCloudNativeAPIGatewayAIQuotaConflict(CheckCloudNativeAPIGatewayAIQuotaConflictRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CheckCloudNativeAPIGatewayAIQuotaConflict", CheckCloudNativeAPIGatewayAIQuotaConflictResponse.class);
    }

    /**
     *上传插件前置操作，获取COS相关信息
     * @param req CheckCloudNativeAPIGatewayMCPRouteMatchRequest
     * @return CheckCloudNativeAPIGatewayMCPRouteMatchResponse
     * @throws TencentCloudSDKException
     */
    public CheckCloudNativeAPIGatewayMCPRouteMatchResponse CheckCloudNativeAPIGatewayMCPRouteMatch(CheckCloudNativeAPIGatewayMCPRouteMatchRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CheckCloudNativeAPIGatewayMCPRouteMatch", CheckCloudNativeAPIGatewayMCPRouteMatchResponse.class);
    }

    /**
     *修改云原生智能网关MCP Tool
     * @param req CheckCloudNativeAPIGatewayMCPToolVersionExistRequest
     * @return CheckCloudNativeAPIGatewayMCPToolVersionExistResponse
     * @throws TencentCloudSDKException
     */
    public CheckCloudNativeAPIGatewayMCPToolVersionExistResponse CheckCloudNativeAPIGatewayMCPToolVersionExist(CheckCloudNativeAPIGatewayMCPToolVersionExistRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CheckCloudNativeAPIGatewayMCPToolVersionExist", CheckCloudNativeAPIGatewayMCPToolVersionExistResponse.class);
    }

    /**
     *修改云原生智能网关MCP Tool
     * @param req CompareCloudNativeAPIGatewayMCPToolVersionRequest
     * @return CompareCloudNativeAPIGatewayMCPToolVersionResponse
     * @throws TencentCloudSDKException
     */
    public CompareCloudNativeAPIGatewayMCPToolVersionResponse CompareCloudNativeAPIGatewayMCPToolVersion(CompareCloudNativeAPIGatewayMCPToolVersionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CompareCloudNativeAPIGatewayMCPToolVersion", CompareCloudNativeAPIGatewayMCPToolVersionResponse.class);
    }

    /**
     *创建自定义安全服务策略。支持按方向审核、外部鉴权、送审窗口与优先级。3.9.9 起每个资源每项能力合计最多绑定 50 条策略，PII 按日志和转发分别计数。相同资源与策略重复绑定不重复占用。超过上限返回 LimitExceeded.LimitExceeded。
     * @param req CreateAIGWCustomGuardrailPolicyRequest
     * @return CreateAIGWCustomGuardrailPolicyResponse
     * @throws TencentCloudSDKException
     */
    public CreateAIGWCustomGuardrailPolicyResponse CreateAIGWCustomGuardrailPolicy(CreateAIGWCustomGuardrailPolicyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateAIGWCustomGuardrailPolicy", CreateAIGWCustomGuardrailPolicyResponse.class);
    }

    /**
     *创建指定网关实例的 AUTO 路由推荐。
     * @param req CreateAIGWLLMAutoRouteRecommendationRequest
     * @return CreateAIGWLLMAutoRouteRecommendationResponse
     * @throws TencentCloudSDKException
     */
    public CreateAIGWLLMAutoRouteRecommendationResponse CreateAIGWLLMAutoRouteRecommendation(CreateAIGWLLMAutoRouteRecommendationRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateAIGWLLMAutoRouteRecommendation", CreateAIGWLLMAutoRouteRecommendationResponse.class);
    }

    /**
     *创建AI网关模型访问组。
     * @param req CreateAIGWMAGRequest
     * @return CreateAIGWMAGResponse
     * @throws TencentCloudSDKException
     */
    public CreateAIGWMAGResponse CreateAIGWMAG(CreateAIGWMAGRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateAIGWMAG", CreateAIGWMAGResponse.class);
    }

    /**
     *创建云原生API网关实例
     * @param req CreateCloudNativeAPIGatewayRequest
     * @return CreateCloudNativeAPIGatewayResponse
     * @throws TencentCloudSDKException
     */
    public CreateCloudNativeAPIGatewayResponse CreateCloudNativeAPIGateway(CreateCloudNativeAPIGatewayRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateCloudNativeAPIGateway", CreateCloudNativeAPIGatewayResponse.class);
    }

    /**
     *创建AI网关配额

支持消费者和消费者组配额。组配额要求网关版本不低于 3.9.8、组处于 active 且不是系统未分组节点；允许超过上下级预算建议保存。
     * @param req CreateCloudNativeAPIGatewayAIQuotaRequest
     * @return CreateCloudNativeAPIGatewayAIQuotaResponse
     * @throws TencentCloudSDKException
     */
    public CreateCloudNativeAPIGatewayAIQuotaResponse CreateCloudNativeAPIGatewayAIQuota(CreateCloudNativeAPIGatewayAIQuotaRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateCloudNativeAPIGatewayAIQuota", CreateCloudNativeAPIGatewayAIQuotaResponse.class);
    }

    /**
     *创建云原生网关AI服务来源
     * @param req CreateCloudNativeAPIGatewayAIServiceSourceRequest
     * @return CreateCloudNativeAPIGatewayAIServiceSourceResponse
     * @throws TencentCloudSDKException
     */
    public CreateCloudNativeAPIGatewayAIServiceSourceResponse CreateCloudNativeAPIGatewayAIServiceSource(CreateCloudNativeAPIGatewayAIServiceSourceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateCloudNativeAPIGatewayAIServiceSource", CreateCloudNativeAPIGatewayAIServiceSourceResponse.class);
    }

    /**
     *创建云原生网关证书
     * @param req CreateCloudNativeAPIGatewayCertificateRequest
     * @return CreateCloudNativeAPIGatewayCertificateResponse
     * @throws TencentCloudSDKException
     */
    public CreateCloudNativeAPIGatewayCertificateResponse CreateCloudNativeAPIGatewayCertificate(CreateCloudNativeAPIGatewayCertificateRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateCloudNativeAPIGatewayCertificate", CreateCloudNativeAPIGatewayCertificateResponse.class);
    }

    /**
     *创建AI网关消费者。
【消费者 API Key 有效期 v1.0.7】SecretBindType=AutoGenerate 时 AutoSecretKey 支持可选 Validity，期限规则与单条创建一致。Explicit Existing/None 禁止传 AutoSecretKey；省略 SecretBindType 沿用旧绑定推断，不处理 AutoSecretKey。返回 ID 为消费者 ID，不是密钥 ID。
     * @param req CreateCloudNativeAPIGatewayConsumerRequest
     * @return CreateCloudNativeAPIGatewayConsumerResponse
     * @throws TencentCloudSDKException
     */
    public CreateCloudNativeAPIGatewayConsumerResponse CreateCloudNativeAPIGatewayConsumer(CreateCloudNativeAPIGatewayConsumerRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateCloudNativeAPIGatewayConsumer", CreateCloudNativeAPIGatewayConsumerResponse.class);
    }

    /**
     *创建AI 网关消费者组
     * @param req CreateCloudNativeAPIGatewayConsumerGroupRequest
     * @return CreateCloudNativeAPIGatewayConsumerGroupResponse
     * @throws TencentCloudSDKException
     */
    public CreateCloudNativeAPIGatewayConsumerGroupResponse CreateCloudNativeAPIGatewayConsumerGroup(CreateCloudNativeAPIGatewayConsumerGroupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateCloudNativeAPIGatewayConsumerGroup", CreateCloudNativeAPIGatewayConsumerGroupResponse.class);
    }

    /**
     *创建 LLM 模型 API。AUTO 智能路由可通过 ModelServiceRoute.AutoRouteConfig.CompressionEnabled 开启智能压缩，要求 Chat 场景、网关不低于 3.9.9 且具备上下文压缩能力。CompressionStatus、CompressionError 为只读查询字段，提交时忽略。敏感信息路由可通过 SensitiveWordRoute.PolicyIds 引用已启用且覆盖该模型 API 的内容安全策略。
     * @param req CreateCloudNativeAPIGatewayLLMModelAPIRequest
     * @return CreateCloudNativeAPIGatewayLLMModelAPIResponse
     * @throws TencentCloudSDKException
     */
    public CreateCloudNativeAPIGatewayLLMModelAPIResponse CreateCloudNativeAPIGatewayLLMModelAPI(CreateCloudNativeAPIGatewayLLMModelAPIRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateCloudNativeAPIGatewayLLMModelAPI", CreateCloudNativeAPIGatewayLLMModelAPIResponse.class);
    }

    /**
     *创建模型 API 和模型服务的关联关系
     * @param req CreateCloudNativeAPIGatewayLLMModelAPIBindModelServiceRequest
     * @return CreateCloudNativeAPIGatewayLLMModelAPIBindModelServiceResponse
     * @throws TencentCloudSDKException
     */
    public CreateCloudNativeAPIGatewayLLMModelAPIBindModelServiceResponse CreateCloudNativeAPIGatewayLLMModelAPIBindModelService(CreateCloudNativeAPIGatewayLLMModelAPIBindModelServiceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateCloudNativeAPIGatewayLLMModelAPIBindModelService", CreateCloudNativeAPIGatewayLLMModelAPIBindModelServiceResponse.class);
    }

    /**
     *创建AI网关模型单价配置
     * @param req CreateCloudNativeAPIGatewayLLMModelPriceRequest
     * @return CreateCloudNativeAPIGatewayLLMModelPriceResponse
     * @throws TencentCloudSDKException
     */
    public CreateCloudNativeAPIGatewayLLMModelPriceResponse CreateCloudNativeAPIGatewayLLMModelPrice(CreateCloudNativeAPIGatewayLLMModelPriceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateCloudNativeAPIGatewayLLMModelPrice", CreateCloudNativeAPIGatewayLLMModelPriceResponse.class);
    }

    /**
     *创建指定网关实例内的 LLM 模型服务。同一网关下 Name 唯一。可为明确请求 gzip 的供应商选择是否关闭上游压缩协商。
     * @param req CreateCloudNativeAPIGatewayLLMModelServiceRequest
     * @return CreateCloudNativeAPIGatewayLLMModelServiceResponse
     * @throws TencentCloudSDKException
     */
    public CreateCloudNativeAPIGatewayLLMModelServiceResponse CreateCloudNativeAPIGatewayLLMModelService(CreateCloudNativeAPIGatewayLLMModelServiceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateCloudNativeAPIGatewayLLMModelService", CreateCloudNativeAPIGatewayLLMModelServiceResponse.class);
    }

    /**
     *上传插件前置操作，获取COS相关信息
     * @param req CreateCloudNativeAPIGatewayMCPRouteRequest
     * @return CreateCloudNativeAPIGatewayMCPRouteResponse
     * @throws TencentCloudSDKException
     */
    public CreateCloudNativeAPIGatewayMCPRouteResponse CreateCloudNativeAPIGatewayMCPRoute(CreateCloudNativeAPIGatewayMCPRouteRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateCloudNativeAPIGatewayMCPRoute", CreateCloudNativeAPIGatewayMCPRouteResponse.class);
    }

    /**
     *创建AI网关MCP Server
     * @param req CreateCloudNativeAPIGatewayMCPServerRequest
     * @return CreateCloudNativeAPIGatewayMCPServerResponse
     * @throws TencentCloudSDKException
     */
    public CreateCloudNativeAPIGatewayMCPServerResponse CreateCloudNativeAPIGatewayMCPServer(CreateCloudNativeAPIGatewayMCPServerRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateCloudNativeAPIGatewayMCPServer", CreateCloudNativeAPIGatewayMCPServerResponse.class);
    }

    /**
     *创建AI网关MCP Tool
     * @param req CreateCloudNativeAPIGatewayMCPToolRequest
     * @return CreateCloudNativeAPIGatewayMCPToolResponse
     * @throws TencentCloudSDKException
     */
    public CreateCloudNativeAPIGatewayMCPToolResponse CreateCloudNativeAPIGatewayMCPTool(CreateCloudNativeAPIGatewayMCPToolRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateCloudNativeAPIGatewayMCPTool", CreateCloudNativeAPIGatewayMCPToolResponse.class);
    }

    /**
     *创建MCP Tool分组
     * @param req CreateCloudNativeAPIGatewayMCPToolGroupRequest
     * @return CreateCloudNativeAPIGatewayMCPToolGroupResponse
     * @throws TencentCloudSDKException
     */
    public CreateCloudNativeAPIGatewayMCPToolGroupResponse CreateCloudNativeAPIGatewayMCPToolGroup(CreateCloudNativeAPIGatewayMCPToolGroupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateCloudNativeAPIGatewayMCPToolGroup", CreateCloudNativeAPIGatewayMCPToolGroupResponse.class);
    }

    /**
     *创建消费者密钥。
【消费者批量自动分配 API Key｜修改：内部并发/配额逻辑，字段不变】消费者密钥单条创建在事务中使用与批量预留相同的实例写锁，配额检查使用当前锁定读，避免单条与批量并发绕过配额。仍是单条创建；原 GenerateType、请求字段、既有配额错误语义及 Result.Success/ID 不变，不增加 ConsumerIds/ClientToken。
【消费者 API Key 有效期 v1.0.7】私有消费者 ApiKey 新增可选 Validity。网关版本 >=3.9.9 省略时默认 90 个自然日、Asia/Shanghai；显式 Permanent 表示永久，旧版本省略保持永久、显式传入拒绝。System 新 Key 初始化一次性明文展示机会；Custom/KMS 不授予展示机会。有限期 KMS 依赖服务端同步能力。
     * @param req CreateCloudNativeAPIGatewaySecretKeyRequest
     * @return CreateCloudNativeAPIGatewaySecretKeyResponse
     * @throws TencentCloudSDKException
     */
    public CreateCloudNativeAPIGatewaySecretKeyResponse CreateCloudNativeAPIGatewaySecretKey(CreateCloudNativeAPIGatewaySecretKeyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateCloudNativeAPIGatewaySecretKey", CreateCloudNativeAPIGatewaySecretKeyResponse.class);
    }

    /**
     *创建或编辑云原生网关访问控制
     * @param req CreateOrModifyCloudNativeAPIGatewayIPRestrictionRequest
     * @return CreateOrModifyCloudNativeAPIGatewayIPRestrictionResponse
     * @throws TencentCloudSDKException
     */
    public CreateOrModifyCloudNativeAPIGatewayIPRestrictionResponse CreateOrModifyCloudNativeAPIGatewayIPRestriction(CreateOrModifyCloudNativeAPIGatewayIPRestrictionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateOrModifyCloudNativeAPIGatewayIPRestriction", CreateOrModifyCloudNativeAPIGatewayIPRestrictionResponse.class);
    }

    /**
     *先清理该策略的 Route 插件投影，再删除策略和绑定。清理失败返回 Result.Success=false，保留策略供排障后重试；不删除绑定的模型、MCP、Agent 或审核引擎服务。网关需满足最低版本 3.9.6，且已安装、启用并加载 cngw-ai-custom-guardrail。创建、修改、删除要求网关处于稳定 Running 状态，升级/回滚/撤销升级期间不能修改策略。

本产品为 cngw，版本为 2023-04-18。公共参数及签名按云 API 规范配置；在 API Explorer 选择目标环境，示例正文仅为业务参数，中文诊断示例以公共参数 Language=zh-CN 为前提。响应业务字段统一位于 Response.Result，Response.RequestId 为云 API 请求 ID；HTTP 成功不代表 Result.Success=true。示例 ID、域名和鉴权值均为占位内容，须替换为实际值。
     * @param req DeleteAIGWCustomGuardrailPolicyRequest
     * @return DeleteAIGWCustomGuardrailPolicyResponse
     * @throws TencentCloudSDKException
     */
    public DeleteAIGWCustomGuardrailPolicyResponse DeleteAIGWCustomGuardrailPolicy(DeleteAIGWCustomGuardrailPolicyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteAIGWCustomGuardrailPolicy", DeleteAIGWCustomGuardrailPolicyResponse.class);
    }

    /**
     *删除指定网关实例下的自定义模型。
     * @param req DeleteAIGWLLMCustomModelRequest
     * @return DeleteAIGWLLMCustomModelResponse
     * @throws TencentCloudSDKException
     */
    public DeleteAIGWLLMCustomModelResponse DeleteAIGWLLMCustomModel(DeleteAIGWLLMCustomModelRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteAIGWLLMCustomModel", DeleteAIGWLLMCustomModelResponse.class);
    }

    /**
     *删除AI网关模型访问组。
     * @param req DeleteAIGWMAGRequest
     * @return DeleteAIGWMAGResponse
     * @throws TencentCloudSDKException
     */
    public DeleteAIGWMAGResponse DeleteAIGWMAG(DeleteAIGWMAGRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteAIGWMAG", DeleteAIGWMAGResponse.class);
    }

    /**
     *删除云原生API网关实例
     * @param req DeleteCloudNativeAPIGatewayRequest
     * @return DeleteCloudNativeAPIGatewayResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCloudNativeAPIGatewayResponse DeleteCloudNativeAPIGateway(DeleteCloudNativeAPIGatewayRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCloudNativeAPIGateway", DeleteCloudNativeAPIGatewayResponse.class);
    }

    /**
     *删除AI网关配额

按规则 Id 删除 Consumer 或 ConsumerGroup 配额；组织失效后仍可删除其规则。成功无业务 Result 字段。
     * @param req DeleteCloudNativeAPIGatewayAIQuotaRequest
     * @return DeleteCloudNativeAPIGatewayAIQuotaResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCloudNativeAPIGatewayAIQuotaResponse DeleteCloudNativeAPIGatewayAIQuota(DeleteCloudNativeAPIGatewayAIQuotaRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCloudNativeAPIGatewayAIQuota", DeleteCloudNativeAPIGatewayAIQuotaResponse.class);
    }

    /**
     *删除云原生网关AI服务来源
     * @param req DeleteCloudNativeAPIGatewayAIServiceSourceRequest
     * @return DeleteCloudNativeAPIGatewayAIServiceSourceResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCloudNativeAPIGatewayAIServiceSourceResponse DeleteCloudNativeAPIGatewayAIServiceSource(DeleteCloudNativeAPIGatewayAIServiceSourceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCloudNativeAPIGatewayAIServiceSource", DeleteCloudNativeAPIGatewayAIServiceSourceResponse.class);
    }

    /**
     *删除云原生网关证书
     * @param req DeleteCloudNativeAPIGatewayCertificateRequest
     * @return DeleteCloudNativeAPIGatewayCertificateResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCloudNativeAPIGatewayCertificateResponse DeleteCloudNativeAPIGatewayCertificate(DeleteCloudNativeAPIGatewayCertificateRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCloudNativeAPIGatewayCertificate", DeleteCloudNativeAPIGatewayCertificateResponse.class);
    }

    /**
     *删除AI 网关消费者（被绑定到消费者组/密钥时需先解绑）。
     * @param req DeleteCloudNativeAPIGatewayConsumerRequest
     * @return DeleteCloudNativeAPIGatewayConsumerResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCloudNativeAPIGatewayConsumerResponse DeleteCloudNativeAPIGatewayConsumer(DeleteCloudNativeAPIGatewayConsumerRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCloudNativeAPIGatewayConsumer", DeleteCloudNativeAPIGatewayConsumerResponse.class);
    }

    /**
     *删除AI网关消费者组

同步组仅在 soft_deleted 状态且全部依赖已清理后允许手动硬删除；ConsumerGroupId 使用组织 UUID。存在配额规则时须先删除规则，单纯停用不能解除依赖。硬删除时重新校验，依赖变化可能导致删除失败。
     * @param req DeleteCloudNativeAPIGatewayConsumerGroupRequest
     * @return DeleteCloudNativeAPIGatewayConsumerGroupResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCloudNativeAPIGatewayConsumerGroupResponse DeleteCloudNativeAPIGatewayConsumerGroup(DeleteCloudNativeAPIGatewayConsumerGroupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCloudNativeAPIGatewayConsumerGroup", DeleteCloudNativeAPIGatewayConsumerGroupResponse.class);
    }

    /**
     *删除云原生网关访问控制
     * @param req DeleteCloudNativeAPIGatewayIPRestrictionRequest
     * @return DeleteCloudNativeAPIGatewayIPRestrictionResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCloudNativeAPIGatewayIPRestrictionResponse DeleteCloudNativeAPIGatewayIPRestriction(DeleteCloudNativeAPIGatewayIPRestrictionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCloudNativeAPIGatewayIPRestriction", DeleteCloudNativeAPIGatewayIPRestrictionResponse.class);
    }

    /**
     *删除模型API 缓存策略
     * @param req DeleteCloudNativeAPIGatewayLLMCacheRequest
     * @return DeleteCloudNativeAPIGatewayLLMCacheResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCloudNativeAPIGatewayLLMCacheResponse DeleteCloudNativeAPIGatewayLLMCache(DeleteCloudNativeAPIGatewayLLMCacheRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCloudNativeAPIGatewayLLMCache", DeleteCloudNativeAPIGatewayLLMCacheResponse.class);
    }

    /**
     *删除 LLM 模型 API。
     * @param req DeleteCloudNativeAPIGatewayLLMModelAPIRequest
     * @return DeleteCloudNativeAPIGatewayLLMModelAPIResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCloudNativeAPIGatewayLLMModelAPIResponse DeleteCloudNativeAPIGatewayLLMModelAPI(DeleteCloudNativeAPIGatewayLLMModelAPIRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCloudNativeAPIGatewayLLMModelAPI", DeleteCloudNativeAPIGatewayLLMModelAPIResponse.class);
    }

    /**
     *删除模型 API 和模型服务的关联关系
     * @param req DeleteCloudNativeAPIGatewayLLMModelAPIBindModelServiceRequest
     * @return DeleteCloudNativeAPIGatewayLLMModelAPIBindModelServiceResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCloudNativeAPIGatewayLLMModelAPIBindModelServiceResponse DeleteCloudNativeAPIGatewayLLMModelAPIBindModelService(DeleteCloudNativeAPIGatewayLLMModelAPIBindModelServiceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCloudNativeAPIGatewayLLMModelAPIBindModelService", DeleteCloudNativeAPIGatewayLLMModelAPIBindModelServiceResponse.class);
    }

    /**
     *删除AI网关LLM模型单价配置
     * @param req DeleteCloudNativeAPIGatewayLLMModelPriceRequest
     * @return DeleteCloudNativeAPIGatewayLLMModelPriceResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCloudNativeAPIGatewayLLMModelPriceResponse DeleteCloudNativeAPIGatewayLLMModelPrice(DeleteCloudNativeAPIGatewayLLMModelPriceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCloudNativeAPIGatewayLLMModelPrice", DeleteCloudNativeAPIGatewayLLMModelPriceResponse.class);
    }

    /**
     *删除 LLM 模型服务（被模型 API 绑定时需先解绑）。
     * @param req DeleteCloudNativeAPIGatewayLLMModelServiceRequest
     * @return DeleteCloudNativeAPIGatewayLLMModelServiceResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCloudNativeAPIGatewayLLMModelServiceResponse DeleteCloudNativeAPIGatewayLLMModelService(DeleteCloudNativeAPIGatewayLLMModelServiceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCloudNativeAPIGatewayLLMModelService", DeleteCloudNativeAPIGatewayLLMModelServiceResponse.class);
    }

    /**
     *上传插件前置操作，获取COS相关信息
     * @param req DeleteCloudNativeAPIGatewayMCPRouteRequest
     * @return DeleteCloudNativeAPIGatewayMCPRouteResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCloudNativeAPIGatewayMCPRouteResponse DeleteCloudNativeAPIGatewayMCPRoute(DeleteCloudNativeAPIGatewayMCPRouteRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCloudNativeAPIGatewayMCPRoute", DeleteCloudNativeAPIGatewayMCPRouteResponse.class);
    }

    /**
     *删除AI网关MCP服务
     * @param req DeleteCloudNativeAPIGatewayMCPServerRequest
     * @return DeleteCloudNativeAPIGatewayMCPServerResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCloudNativeAPIGatewayMCPServerResponse DeleteCloudNativeAPIGatewayMCPServer(DeleteCloudNativeAPIGatewayMCPServerRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCloudNativeAPIGatewayMCPServer", DeleteCloudNativeAPIGatewayMCPServerResponse.class);
    }

    /**
     *删除AI网关MCP Tool
     * @param req DeleteCloudNativeAPIGatewayMCPToolRequest
     * @return DeleteCloudNativeAPIGatewayMCPToolResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCloudNativeAPIGatewayMCPToolResponse DeleteCloudNativeAPIGatewayMCPTool(DeleteCloudNativeAPIGatewayMCPToolRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCloudNativeAPIGatewayMCPTool", DeleteCloudNativeAPIGatewayMCPToolResponse.class);
    }

    /**
     *删除MCP Tool 分组
     * @param req DeleteCloudNativeAPIGatewayMCPToolGroupRequest
     * @return DeleteCloudNativeAPIGatewayMCPToolGroupResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCloudNativeAPIGatewayMCPToolGroupResponse DeleteCloudNativeAPIGatewayMCPToolGroup(DeleteCloudNativeAPIGatewayMCPToolGroupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCloudNativeAPIGatewayMCPToolGroup", DeleteCloudNativeAPIGatewayMCPToolGroupResponse.class);
    }

    /**
     *修改云原生智能网关MCP Tool
     * @param req DeleteCloudNativeAPIGatewayMCPToolVersionRequest
     * @return DeleteCloudNativeAPIGatewayMCPToolVersionResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCloudNativeAPIGatewayMCPToolVersionResponse DeleteCloudNativeAPIGatewayMCPToolVersion(DeleteCloudNativeAPIGatewayMCPToolVersionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCloudNativeAPIGatewayMCPToolVersion", DeleteCloudNativeAPIGatewayMCPToolVersionResponse.class);
    }

    /**
     *删除消费者密钥（被绑定时需先解绑）。
【消费者批量自动分配 API Key｜修改：新增未完成批次保护，字段不变】目标密钥属于批次且对应项处于 Pending/Running/Reconciling 时，删除返回 OperationDenied.BatchKeyPending。完成后仍执行原绑定/依赖删除检查；原 GatewayId/SecretKeyId 不变，成功不新增业务 Result。删除已生成密钥不改写批次历史成功，
【消费者 API Key 有效期 v1.0.7】删除私有消费者 ApiKey 后取消尚未发布的临期提醒；不重置一次性明文展示状态。批次历史成功不改写；批次查询仅脱敏，IncludeSecretValues=true 已停用。
     * @param req DeleteCloudNativeAPIGatewaySecretKeyRequest
     * @return DeleteCloudNativeAPIGatewaySecretKeyResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCloudNativeAPIGatewaySecretKeyResponse DeleteCloudNativeAPIGatewaySecretKey(DeleteCloudNativeAPIGatewaySecretKeyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCloudNativeAPIGatewaySecretKey", DeleteCloudNativeAPIGatewaySecretKeyResponse.class);
    }

    /**
     *查询创建或修改消费者组配额时的配置参考。按同配额类型和同周期返回 AllocatedQuota 及可选 SuggestedQuotaLimit，不读取实际用量、不预占额度、不阻止保存。无有效配额祖先时省略 SuggestedQuotaLimit，表示无上级限额约束。要求网关不低于 3.9.8、目标组 active 且非系统未分组节点。
     * @param req DescribeAIGWConsumerGroupAIQuotaAllocationRequest
     * @return DescribeAIGWConsumerGroupAIQuotaAllocationResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAIGWConsumerGroupAIQuotaAllocationResponse DescribeAIGWConsumerGroupAIQuotaAllocation(DescribeAIGWConsumerGroupAIQuotaAllocationRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAIGWConsumerGroupAIQuotaAllocation", DescribeAIGWConsumerGroupAIQuotaAllocationResponse.class);
    }

    /**
     *按当前组与祖先或下级组与直属成员的关系查询实际配额规则、用量和告警。返回启用及停用规则，不为无规则资源补零，不返回 DefaultPolicy。先筛选再分页，告警统计覆盖完整关系范围。自定义和同步组织均按全部父边及全部成员归属确定范围，不按 IsPrimary 筛选，重复资源去重。网关版本不低于 3.9.8，失效组可读取规则。
     * @param req DescribeAIGWConsumerGroupAIQuotaListRequest
     * @return DescribeAIGWConsumerGroupAIQuotaListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAIGWConsumerGroupAIQuotaListResponse DescribeAIGWConsumerGroupAIQuotaList(DescribeAIGWConsumerGroupAIQuotaListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAIGWConsumerGroupAIQuotaList", DescribeAIGWConsumerGroupAIQuotaListResponse.class);
    }

    /**
     *按一种业务资源类型分页查询绑定候选及 Route 占用情况。编辑策略时传 PolicyId 排除自身占用，选择时同时检查 Supported 和 Occupied。当前屏蔽的 Dify/Custom Agent、Legacy SSE MCP 不进入可绑定列表。创建策略时使用 ResourceId，不使用 RouteIds。

本产品为 cngw，版本为 2023-04-18。公共参数及签名按云 API 规范配置；在 API Explorer 选择目标环境，示例正文仅为业务参数，中文诊断示例以公共参数 Language=zh-CN 为前提。响应业务字段统一位于 Response.Result，Response.RequestId 为云 API 请求 ID；HTTP 成功不代表 Result.Success=true。示例 ID、域名和鉴权值均为占位内容，须替换为实际值。
     * @param req DescribeAIGWCustomGuardrailBindableResourcesRequest
     * @return DescribeAIGWCustomGuardrailBindableResourcesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAIGWCustomGuardrailBindableResourcesResponse DescribeAIGWCustomGuardrailBindableResources(DescribeAIGWCustomGuardrailBindableResourcesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAIGWCustomGuardrailBindableResources", DescribeAIGWCustomGuardrailBindableResourcesResponse.class);
    }

    /**
     *查询当前控制面支持的协议分类、业务资源类型、审核方向及限制。会校验网关版本和插件可用性。Limits 是能力说明，不等于创建/修改策略可配置的字段，也不是逐个数据面实例的实时状态。

本产品为 cngw，版本为 2023-04-18。公共参数及签名按云 API 规范配置；在 API Explorer 选择目标环境，示例正文仅为业务参数，中文诊断示例以公共参数 Language=zh-CN 为前提。响应业务字段统一位于 Response.Result，Response.RequestId 为云 API 请求 ID；HTTP 成功不代表 Result.Success=true。示例 ID、域名和鉴权值均为占位内容，须替换为实际值。
     * @param req DescribeAIGWCustomGuardrailCapabilitiesRequest
     * @return DescribeAIGWCustomGuardrailCapabilitiesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAIGWCustomGuardrailCapabilitiesResponse DescribeAIGWCustomGuardrailCapabilities(DescribeAIGWCustomGuardrailCapabilitiesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAIGWCustomGuardrailCapabilities", DescribeAIGWCustomGuardrailCapabilitiesResponse.class);
    }

    /**
     *从网关 RuntimeEventLog 对应 CLS 主题分页查询审核记录，调用前需开启日志投递。按时间倒序返回，查询时间入参为 Unix 秒，记录 Timestamp 为 Unix 毫秒；同一流式业务请求可有多次审核记录。当前查询无导出接口的 1000 条截断限制，使用 Offset/Limit 翻页。

本产品为 cngw，版本为 2023-04-18。公共参数及签名按云 API 规范配置；在 API Explorer 选择目标环境，示例正文仅为业务参数，中文诊断示例以公共参数 Language=zh-CN 为前提。响应业务字段统一位于 Response.Result，Response.RequestId 为云 API 请求 ID；HTTP 成功不代表 Result.Success=true。示例 ID、域名和鉴权值均为占位内容，须替换为实际值。
     * @param req DescribeAIGWCustomGuardrailHitsRequest
     * @return DescribeAIGWCustomGuardrailHitsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAIGWCustomGuardrailHitsResponse DescribeAIGWCustomGuardrailHits(DescribeAIGWCustomGuardrailHitsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAIGWCustomGuardrailHits", DescribeAIGWCustomGuardrailHitsResponse.class);
    }

    /**
     *查询已有策略、脱敏鉴权配置、资源绑定与配置同步状态。Result 本身就是策略对象，不是 Result.Policy。密钥不返回明文，编辑时省略 ApiKey 即可保留。

本产品为 cngw，版本为 2023-04-18。公共参数及签名按云 API 规范配置；在 API Explorer 选择目标环境，示例正文仅为业务参数，中文诊断示例以公共参数 Language=zh-CN 为前提。响应业务字段统一位于 Response.Result，Response.RequestId 为云 API 请求 ID；HTTP 成功不代表 Result.Success=true。示例 ID、域名和鉴权值均为占位内容，须替换为实际值。
     * @param req DescribeAIGWCustomGuardrailPolicyRequest
     * @return DescribeAIGWCustomGuardrailPolicyResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAIGWCustomGuardrailPolicyResponse DescribeAIGWCustomGuardrailPolicy(DescribeAIGWCustomGuardrailPolicyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAIGWCustomGuardrailPolicy", DescribeAIGWCustomGuardrailPolicyResponse.class);
    }

    /**
     *按网关分页查询策略；Limit 必填，范围 1～100，Offset 默认 0。支持名称/描述搜索及配置过滤；同项多值 OR，不同过滤项 AND。Result.DataList 为策略数组。

本产品为 cngw，版本为 2023-04-18。公共参数及签名按云 API 规范配置；在 API Explorer 选择目标环境，示例正文仅为业务参数，中文诊断示例以公共参数 Language=zh-CN 为前提。响应业务字段统一位于 Response.Result，Response.RequestId 为云 API 请求 ID；HTTP 成功不代表 Result.Success=true。示例 ID、域名和鉴权值均为占位内容，须替换为实际值。
     * @param req DescribeAIGWCustomGuardrailPolicyListRequest
     * @return DescribeAIGWCustomGuardrailPolicyListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAIGWCustomGuardrailPolicyListResponse DescribeAIGWCustomGuardrailPolicyList(DescribeAIGWCustomGuardrailPolicyListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAIGWCustomGuardrailPolicyList", DescribeAIGWCustomGuardrailPolicyListResponse.class);
    }

    /**
     *查询指定模型 API 的 IP 黑白名单配置。已配置时返回启用状态、名单类型和地址列表。

在支持空名单回包的管控版本中，未配置 IP 黑白名单或网关不支持该能力时，返回 Enable=false、AddressList=[]，并省略 RestrictionType。
     * @param req DescribeAIGWLLMModelAPIIPRestrictionRequest
     * @return DescribeAIGWLLMModelAPIIPRestrictionResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAIGWLLMModelAPIIPRestrictionResponse DescribeAIGWLLMModelAPIIPRestriction(DescribeAIGWLLMModelAPIIPRestrictionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAIGWLLMModelAPIIPRestriction", DescribeAIGWLLMModelAPIIPRestrictionResponse.class);
    }

    /**
     *查询已启用且当前引擎兼容的多模态模型计费目录，用于选择模型、计价单位及固定计费项。
     * @param req DescribeAIGWLLMModelBillingCatalogsRequest
     * @return DescribeAIGWLLMModelBillingCatalogsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAIGWLLMModelBillingCatalogsResponse DescribeAIGWLLMModelBillingCatalogs(DescribeAIGWLLMModelBillingCatalogsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAIGWLLMModelBillingCatalogs", DescribeAIGWLLMModelBillingCatalogsResponse.class);
    }

    /**
     *查询模型访问组详情。
     * @param req DescribeAIGWMAGRequest
     * @return DescribeAIGWMAGResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAIGWMAGResponse DescribeAIGWMAG(DescribeAIGWMAGRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAIGWMAG", DescribeAIGWMAGResponse.class);
    }

    /**
     *查询模型访问组列表。
     * @param req DescribeAIGWMAGListRequest
     * @return DescribeAIGWMAGListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAIGWMAGListResponse DescribeAIGWMAGList(DescribeAIGWMAGListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAIGWMAGList", DescribeAIGWMAGListResponse.class);
    }

    /**
     *查询云原生网关服务和路由列表
     * @param req DescribeCNGWServicesWithRoutesRequest
     * @return DescribeCNGWServicesWithRoutesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCNGWServicesWithRoutesResponse DescribeCNGWServicesWithRoutes(DescribeCNGWServicesWithRoutesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCNGWServicesWithRoutes", DescribeCNGWServicesWithRoutesResponse.class);
    }

    /**
     *获取云原生API网关实例信息
     * @param req DescribeCloudNativeAPIGatewayRequest
     * @return DescribeCloudNativeAPIGatewayResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayResponse DescribeCloudNativeAPIGateway(DescribeCloudNativeAPIGatewayRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGateway", DescribeCloudNativeAPIGatewayResponse.class);
    }

    /**
     *查询AI网关配额

支持 ConsumerGroup 配额，返回 ConsumerGroupPath、ConsumerGroupActive 及实际用量；失效组的规则仍可查询。
     * @param req DescribeCloudNativeAPIGatewayAIQuotaRequest
     * @return DescribeCloudNativeAPIGatewayAIQuotaResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayAIQuotaResponse DescribeCloudNativeAPIGatewayAIQuota(DescribeCloudNativeAPIGatewayAIQuotaRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayAIQuota", DescribeCloudNativeAPIGatewayAIQuotaResponse.class);
    }

    /**
     *查询AI配额配置列表

支持按 ConsumerGroup 查询组自身配额，默认仍只查询 Consumer；返回组路径、有效状态及实际用量。上下级关联配额请使用 DescribeAIGWConsumerGroupAIQuotaList。
     * @param req DescribeCloudNativeAPIGatewayAIQuotaListRequest
     * @return DescribeCloudNativeAPIGatewayAIQuotaListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayAIQuotaListResponse DescribeCloudNativeAPIGatewayAIQuotaList(DescribeCloudNativeAPIGatewayAIQuotaListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayAIQuotaList", DescribeCloudNativeAPIGatewayAIQuotaListResponse.class);
    }

    /**
     *查询云原生网关AI服务来源
     * @param req DescribeCloudNativeAPIGatewayAIServiceSourceListRequest
     * @return DescribeCloudNativeAPIGatewayAIServiceSourceListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayAIServiceSourceListResponse DescribeCloudNativeAPIGatewayAIServiceSourceList(DescribeCloudNativeAPIGatewayAIServiceSourceListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayAIServiceSourceList", DescribeCloudNativeAPIGatewayAIServiceSourceListResponse.class);
    }

    /**
     *查询云原生网关单个证书详情
     * @param req DescribeCloudNativeAPIGatewayCertificateDetailsRequest
     * @return DescribeCloudNativeAPIGatewayCertificateDetailsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayCertificateDetailsResponse DescribeCloudNativeAPIGatewayCertificateDetails(DescribeCloudNativeAPIGatewayCertificateDetailsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayCertificateDetails", DescribeCloudNativeAPIGatewayCertificateDetailsResponse.class);
    }

    /**
     *查询云原生网关证书列表
     * @param req DescribeCloudNativeAPIGatewayCertificatesRequest
     * @return DescribeCloudNativeAPIGatewayCertificatesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayCertificatesResponse DescribeCloudNativeAPIGatewayCertificates(DescribeCloudNativeAPIGatewayCertificatesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayCertificates", DescribeCloudNativeAPIGatewayCertificatesResponse.class);
    }

    /**
     *查询云原生消费者详情

组织架构扩展：保留原消费者详情与完整字段，ConsumerGroups 补齐对应组织成员关系；同步成员保持目录归属隔离。
     * @param req DescribeCloudNativeAPIGatewayConsumerRequest
     * @return DescribeCloudNativeAPIGatewayConsumerResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayConsumerResponse DescribeCloudNativeAPIGatewayConsumer(DescribeCloudNativeAPIGatewayConsumerRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayConsumer", DescribeCloudNativeAPIGatewayConsumerResponse.class);
    }

    /**
     *查询消费者组详情。

组织架构扩展：ConsumerGroupId 同时支持原 cg-* 和组织部门 UUID；保留状态、数量、时间和描述逻辑。原普通组状态为 Enable/Disable，目录部门状态为 active/disabled/soft_deleted。
     * @param req DescribeCloudNativeAPIGatewayConsumerGroupRequest
     * @return DescribeCloudNativeAPIGatewayConsumerGroupResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayConsumerGroupResponse DescribeCloudNativeAPIGatewayConsumerGroup(DescribeCloudNativeAPIGatewayConsumerGroupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayConsumerGroup", DescribeCloudNativeAPIGatewayConsumerGroupResponse.class);
    }

    /**
     *查询消费者组平铺列表。普通查询在 GatewayVersion≥3.9.8 的 AI 网关中合并存量组、自定义部门和已配置同步源的部门（含暂停源）；其他网关保留原查询。默认排除系统根、未归属、软删除及旧组的重复投影，Status=soft_deleted 可显式查询暂留部门。UseToBind=true 或指定 ResourceId 时仍只查询原授权消费者组。统一分页顺序：存量组原 id 倒序、自定义部门、按 SourceId 字典序的同步部门；各来源内按 Name、ExternalId、ID 升序。组织变化导致本次查询无法一致读取时返回 OperationDenied（OrganizationSnapshotChanged），应重试本次请求。不新增 Revision 或跨请求快照保证。新行为需配套发布管控及 Kong common 插件。
     * @param req DescribeCloudNativeAPIGatewayConsumerGroupListRequest
     * @return DescribeCloudNativeAPIGatewayConsumerGroupListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayConsumerGroupListResponse DescribeCloudNativeAPIGatewayConsumerGroupList(DescribeCloudNativeAPIGatewayConsumerGroupListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayConsumerGroupList", DescribeCloudNativeAPIGatewayConsumerGroupListResponse.class);
    }

    /**
     *查询消费者列表。

组织架构扩展：支持 SyncSourceId、WithoutSyncSource、Origin、Status；Origin 使用 manual/sync，Status 使用 active/disabled/soft_deleted。保留原筛选、分页、返回模型及字段。
     * @param req DescribeCloudNativeAPIGatewayConsumerListRequest
     * @return DescribeCloudNativeAPIGatewayConsumerListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayConsumerListResponse DescribeCloudNativeAPIGatewayConsumerList(DescribeCloudNativeAPIGatewayConsumerListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayConsumerList", DescribeCloudNativeAPIGatewayConsumerListResponse.class);
    }

    /**
     *查询云原生网关访问控制
     * @param req DescribeCloudNativeAPIGatewayIPRestrictionRequest
     * @return DescribeCloudNativeAPIGatewayIPRestrictionResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayIPRestrictionResponse DescribeCloudNativeAPIGatewayIPRestriction(DescribeCloudNativeAPIGatewayIPRestrictionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayIPRestriction", DescribeCloudNativeAPIGatewayIPRestrictionResponse.class);
    }

    /**
     *查询 模型API 缓存策略
     * @param req DescribeCloudNativeAPIGatewayLLMCacheRequest
     * @return DescribeCloudNativeAPIGatewayLLMCacheResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayLLMCacheResponse DescribeCloudNativeAPIGatewayLLMCache(DescribeCloudNativeAPIGatewayLLMCacheRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayLLMCache", DescribeCloudNativeAPIGatewayLLMCacheResponse.class);
    }

    /**
     *分页查询模型API缓存策略列表
     * @param req DescribeCloudNativeAPIGatewayLLMCacheListRequest
     * @return DescribeCloudNativeAPIGatewayLLMCacheListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayLLMCacheListResponse DescribeCloudNativeAPIGatewayLLMCacheList(DescribeCloudNativeAPIGatewayLLMCacheListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayLLMCacheList", DescribeCloudNativeAPIGatewayLLMCacheListResponse.class);
    }

    /**
     *查询模型API缓存策略配置汇总信息
     * @param req DescribeCloudNativeAPIGatewayLLMCacheOverviewRequest
     * @return DescribeCloudNativeAPIGatewayLLMCacheOverviewResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayLLMCacheOverviewResponse DescribeCloudNativeAPIGatewayLLMCacheOverview(DescribeCloudNativeAPIGatewayLLMCacheOverviewRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayLLMCacheOverview", DescribeCloudNativeAPIGatewayLLMCacheOverviewResponse.class);
    }

    /**
     *查询单个 LLM 模型 API 详情。
     * @param req DescribeCloudNativeAPIGatewayLLMModelAPIRequest
     * @return DescribeCloudNativeAPIGatewayLLMModelAPIResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayLLMModelAPIResponse DescribeCloudNativeAPIGatewayLLMModelAPI(DescribeCloudNativeAPIGatewayLLMModelAPIRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayLLMModelAPI", DescribeCloudNativeAPIGatewayLLMModelAPIResponse.class);
    }

    /**
     *查询指定网关实例下的所有 LLM 模型 API 列表。支持按名称关键词模糊搜索、按过滤器筛选，以及分页查询。用于绑定场景时，可通过 ConsumerGroupId 和 UseToBind 参数筛选可绑定的模型 API。
     * @param req DescribeCloudNativeAPIGatewayLLMModelAPIsRequest
     * @return DescribeCloudNativeAPIGatewayLLMModelAPIsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayLLMModelAPIsResponse DescribeCloudNativeAPIGatewayLLMModelAPIs(DescribeCloudNativeAPIGatewayLLMModelAPIsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayLLMModelAPIs", DescribeCloudNativeAPIGatewayLLMModelAPIsResponse.class);
    }

    /**
     *查询 AI 网关LLM模型单价列表
     * @param req DescribeCloudNativeAPIGatewayLLMModelPriceListRequest
     * @return DescribeCloudNativeAPIGatewayLLMModelPriceListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayLLMModelPriceListResponse DescribeCloudNativeAPIGatewayLLMModelPriceList(DescribeCloudNativeAPIGatewayLLMModelPriceListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayLLMModelPriceList", DescribeCloudNativeAPIGatewayLLMModelPriceListResponse.class);
    }

    /**
     *查询单个 LLM 模型服务详情。
     * @param req DescribeCloudNativeAPIGatewayLLMModelServiceRequest
     * @return DescribeCloudNativeAPIGatewayLLMModelServiceResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayLLMModelServiceResponse DescribeCloudNativeAPIGatewayLLMModelService(DescribeCloudNativeAPIGatewayLLMModelServiceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayLLMModelService", DescribeCloudNativeAPIGatewayLLMModelServiceResponse.class);
    }

    /**
     *查询 LLM 模型服务列表。
     * @param req DescribeCloudNativeAPIGatewayLLMModelServicesRequest
     * @return DescribeCloudNativeAPIGatewayLLMModelServicesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayLLMModelServicesResponse DescribeCloudNativeAPIGatewayLLMModelServices(DescribeCloudNativeAPIGatewayLLMModelServicesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayLLMModelServices", DescribeCloudNativeAPIGatewayLLMModelServicesResponse.class);
    }

    /**
     *查询指定模型 API 或模型服务的有序参数改写规则。

资源上仍是旧结构时，本次响应转换成有序规则返回，不会改写已保存的配置。未配置或配置不可读时不返回 Result。Schema 为 v2。Legacy 为 true 表示该配置或动作来自旧结构。
     * @param req DescribeCloudNativeAPIGatewayLLMParamRewritesV2Request
     * @return DescribeCloudNativeAPIGatewayLLMParamRewritesV2Response
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayLLMParamRewritesV2Response DescribeCloudNativeAPIGatewayLLMParamRewritesV2(DescribeCloudNativeAPIGatewayLLMParamRewritesV2Request req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayLLMParamRewritesV2", DescribeCloudNativeAPIGatewayLLMParamRewritesV2Response.class);
    }

    /**
     *查询 AI 网关 Token 用量列表。网关版本不低于 3.9.8 且 Dimension=ConsumerGroup 时，未指定节点筛选则列出 Kong CP 当前目录的全部真实节点，包含同步、自定义、禁用及保留中的软删节点，排除合成展示节点。按当前名称、节点 UUID 升序，先分页节点再查询历史指标；无调用节点仍返回，Token 与请求数补零。节点指标包含历史下属，同一请求可计入多个组行，不能逐行相加作为网关总量。 网关版本不低于 3.9.8 时，所有支持维度的消费者组筛选统一为 ConsumerGroupId / ConsumerGroupName，均按历史归属查询；旧 OrganizationNodeId / OrganizationNodeName 筛选不再接受。
     * @param req DescribeCloudNativeAPIGatewayLLMTokenUsageListRequest
     * @return DescribeCloudNativeAPIGatewayLLMTokenUsageListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayLLMTokenUsageListResponse DescribeCloudNativeAPIGatewayLLMTokenUsageList(DescribeCloudNativeAPIGatewayLLMTokenUsageListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayLLMTokenUsageList", DescribeCloudNativeAPIGatewayLLMTokenUsageListResponse.class);
    }

    /**
     *查询 AI 网关 Token 用量汇总。网关版本不低于 3.9.8 且 Dimension=ConsumerGroup 时，按历史归属对日志并集去重统计；无节点筛选则查询全部成功归属且祖先集合非空的日志，不依赖当前组织目录候选。返回一份汇总，TopConsumers 为空数组。 网关版本不低于 3.9.8 时，所有支持维度的消费者组筛选统一为 ConsumerGroupId / ConsumerGroupName，均按历史归属查询；旧 OrganizationNodeId / OrganizationNodeName 筛选不再接受。
     * @param req DescribeCloudNativeAPIGatewayLLMTokenUsageStatisticsRequest
     * @return DescribeCloudNativeAPIGatewayLLMTokenUsageStatisticsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayLLMTokenUsageStatisticsResponse DescribeCloudNativeAPIGatewayLLMTokenUsageStatistics(DescribeCloudNativeAPIGatewayLLMTokenUsageStatisticsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayLLMTokenUsageStatistics", DescribeCloudNativeAPIGatewayLLMTokenUsageStatisticsResponse.class);
    }

    /**
     *上传插件前置操作，获取COS相关信息
     * @param req DescribeCloudNativeAPIGatewayMCPRouteListRequest
     * @return DescribeCloudNativeAPIGatewayMCPRouteListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayMCPRouteListResponse DescribeCloudNativeAPIGatewayMCPRouteList(DescribeCloudNativeAPIGatewayMCPRouteListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayMCPRouteList", DescribeCloudNativeAPIGatewayMCPRouteListResponse.class);
    }

    /**
     *查询AI 网关MCP服务信息
     * @param req DescribeCloudNativeAPIGatewayMCPServerRequest
     * @return DescribeCloudNativeAPIGatewayMCPServerResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayMCPServerResponse DescribeCloudNativeAPIGatewayMCPServer(DescribeCloudNativeAPIGatewayMCPServerRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayMCPServer", DescribeCloudNativeAPIGatewayMCPServerResponse.class);
    }

    /**
     *查看 MCP Server ACL
     * @param req DescribeCloudNativeAPIGatewayMCPServerACLRequest
     * @return DescribeCloudNativeAPIGatewayMCPServerACLResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayMCPServerACLResponse DescribeCloudNativeAPIGatewayMCPServerACL(DescribeCloudNativeAPIGatewayMCPServerACLRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayMCPServerACL", DescribeCloudNativeAPIGatewayMCPServerACLResponse.class);
    }

    /**
     *查询 MCP Server 的认证配置
     * @param req DescribeCloudNativeAPIGatewayMCPServerAuthRequest
     * @return DescribeCloudNativeAPIGatewayMCPServerAuthResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayMCPServerAuthResponse DescribeCloudNativeAPIGatewayMCPServerAuth(DescribeCloudNativeAPIGatewayMCPServerAuthRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayMCPServerAuth", DescribeCloudNativeAPIGatewayMCPServerAuthResponse.class);
    }

    /**
     *AI网关查询MCP服务列表
     * @param req DescribeCloudNativeAPIGatewayMCPServerListRequest
     * @return DescribeCloudNativeAPIGatewayMCPServerListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayMCPServerListResponse DescribeCloudNativeAPIGatewayMCPServerList(DescribeCloudNativeAPIGatewayMCPServerListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayMCPServerList", DescribeCloudNativeAPIGatewayMCPServerListResponse.class);
    }

    /**
     *查看AI网关MCP Tool
     * @param req DescribeCloudNativeAPIGatewayMCPToolRequest
     * @return DescribeCloudNativeAPIGatewayMCPToolResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayMCPToolResponse DescribeCloudNativeAPIGatewayMCPTool(DescribeCloudNativeAPIGatewayMCPToolRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayMCPTool", DescribeCloudNativeAPIGatewayMCPToolResponse.class);
    }

    /**
     *查询云原生网关 MCP Server 下所有 Tool 的 ACL 状态一览（含 Server ACLType 回显）。
     * @param req DescribeCloudNativeAPIGatewayMCPToolACLListRequest
     * @return DescribeCloudNativeAPIGatewayMCPToolACLListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayMCPToolACLListResponse DescribeCloudNativeAPIGatewayMCPToolACLList(DescribeCloudNativeAPIGatewayMCPToolACLListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayMCPToolACLList", DescribeCloudNativeAPIGatewayMCPToolACLListResponse.class);
    }

    /**
     *查询MCP Tool分组的详情
     * @param req DescribeCloudNativeAPIGatewayMCPToolGroupRequest
     * @return DescribeCloudNativeAPIGatewayMCPToolGroupResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayMCPToolGroupResponse DescribeCloudNativeAPIGatewayMCPToolGroup(DescribeCloudNativeAPIGatewayMCPToolGroupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayMCPToolGroup", DescribeCloudNativeAPIGatewayMCPToolGroupResponse.class);
    }

    /**
     *查询MCP Tool分组内 Tool 列表（分页）
     * @param req DescribeCloudNativeAPIGatewayMCPToolGroupToolListRequest
     * @return DescribeCloudNativeAPIGatewayMCPToolGroupToolListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayMCPToolGroupToolListResponse DescribeCloudNativeAPIGatewayMCPToolGroupToolList(DescribeCloudNativeAPIGatewayMCPToolGroupToolListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayMCPToolGroupToolList", DescribeCloudNativeAPIGatewayMCPToolGroupToolListResponse.class);
    }

    /**
     *查询批量导入MCP Tools的任务进度
     * @param req DescribeCloudNativeAPIGatewayMCPToolImportTaskRequest
     * @return DescribeCloudNativeAPIGatewayMCPToolImportTaskResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayMCPToolImportTaskResponse DescribeCloudNativeAPIGatewayMCPToolImportTask(DescribeCloudNativeAPIGatewayMCPToolImportTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayMCPToolImportTask", DescribeCloudNativeAPIGatewayMCPToolImportTaskResponse.class);
    }

    /**
     *查询 AI 网关MCP Tool 列表
     * @param req DescribeCloudNativeAPIGatewayMCPToolListRequest
     * @return DescribeCloudNativeAPIGatewayMCPToolListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayMCPToolListResponse DescribeCloudNativeAPIGatewayMCPToolList(DescribeCloudNativeAPIGatewayMCPToolListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayMCPToolList", DescribeCloudNativeAPIGatewayMCPToolListResponse.class);
    }

    /**
     *修改云原生智能网关MCP Tool
     * @param req DescribeCloudNativeAPIGatewayMCPToolVersionRequest
     * @return DescribeCloudNativeAPIGatewayMCPToolVersionResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayMCPToolVersionResponse DescribeCloudNativeAPIGatewayMCPToolVersion(DescribeCloudNativeAPIGatewayMCPToolVersionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayMCPToolVersion", DescribeCloudNativeAPIGatewayMCPToolVersionResponse.class);
    }

    /**
     *修改云原生智能网关MCP Tool
     * @param req DescribeCloudNativeAPIGatewayMCPToolVersionListRequest
     * @return DescribeCloudNativeAPIGatewayMCPToolVersionListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayMCPToolVersionListResponse DescribeCloudNativeAPIGatewayMCPToolVersionList(DescribeCloudNativeAPIGatewayMCPToolVersionListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayMCPToolVersionList", DescribeCloudNativeAPIGatewayMCPToolVersionListResponse.class);
    }

    /**
     *从OpenAPI文件中解析出可导入的MCP tools
     * @param req DescribeCloudNativeAPIGatewayMCPToolsFromFileRequest
     * @return DescribeCloudNativeAPIGatewayMCPToolsFromFileResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayMCPToolsFromFileResponse DescribeCloudNativeAPIGatewayMCPToolsFromFile(DescribeCloudNativeAPIGatewayMCPToolsFromFileRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayMCPToolsFromFile", DescribeCloudNativeAPIGatewayMCPToolsFromFileResponse.class);
    }

    /**
     *查询密钥详情（SecretValue 字段会被掩码）。
普通版批量新建密钥的生成来源扩展：新页面按需 IncludeCreationInfo=true，省略/false 保持原响应字段。原 GenerateType 不新增 Batch；批量记录仍为 System。
【消费者批量自动分配 API Key｜修改：可选参数及可选出参】增加可选 IncludeCreationInfo（默认 false）。仅 true 且 ResourceType=Consumer 时在原 Result 增加 CredentialGenerateType、CreationSource、BatchId 三个非必返字段；省略/false 保持旧响应。原字段、SecretValue 脱敏和单条详情结构不变。
【消费者 API Key 有效期 v1.0.7】消费者私有 ApiKey 返回 ExpireTime、ExpireDate、ExpireTimeZone、ReminderDays、ExpireVersion、ExpirationStatus、ExpirationSyncStatus、DisableReason、RecoveryTime，以及 CanRevealSecretValue。ExpireTime 为 UTC RFC3339 最后有效秒；原 Status 仍为 Enable/Disable，过期由 ExpirationStatus 表示。非适用类型不启用有效期能力。CanRevealSecretValue 仅为提示，明文读取时原子复核。
     * @param req DescribeCloudNativeAPIGatewaySecretKeyRequest
     * @return DescribeCloudNativeAPIGatewaySecretKeyResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewaySecretKeyResponse DescribeCloudNativeAPIGatewaySecretKey(DescribeCloudNativeAPIGatewaySecretKeyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewaySecretKey", DescribeCloudNativeAPIGatewaySecretKeyResponse.class);
    }

    /**
     *查询密钥列表。
普通版批量新建密钥的生成来源扩展：新页面按需 IncludeCreationInfo=true，省略/false 保持原响应字段。原 GenerateType 不新增 Batch；批量记录仍为 System。
【消费者批量自动分配 API Key｜修改：可选参数、可选出参及筛选】增加可选 IncludeCreationInfo（默认 false）。仅 true 且 ResourceType=Consumer 时在原 Result.SecretKeys[] 增加 CredentialGenerateType、CreationSource、BatchId 三个非必返字段；Result.TotalCount/SecretKeys 结构不变。Filters 新增 CredentialGenerateType、CreationSource，先过滤后计数分页，与是否返回来源字段独立；保留原 GenerateType 枚举和原分页上限。
【消费者 API Key 有效期 v1.0.7】消费者私有 ApiKey 支持 ExpirationStatus=Permanent/Valid/ExpiringSoon/Expired 筛选；与其它筛选 AND，同字段多值 OR。Result.ExpiringSoonCount 统计可见、启用、未过期且 7 天内到期的 Key，应用其它筛选但忽略 ExpirationStatus 和分页；TotalCount 应用全部筛选。UseToBind=true 排除已过期 Key。新增详情同源的有效期及一次性展示提示字段。
     * @param req DescribeCloudNativeAPIGatewaySecretKeyListRequest
     * @return DescribeCloudNativeAPIGatewaySecretKeyListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewaySecretKeyListResponse DescribeCloudNativeAPIGatewaySecretKeyList(DescribeCloudNativeAPIGatewaySecretKeyListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewaySecretKeyList", DescribeCloudNativeAPIGatewaySecretKeyListResponse.class);
    }

    /**
     *查询密钥明文值（KMS 类型密钥不可获取）。
【消费者 API Key 有效期 v1.0.7】消费者 ApiKey 明文仅一次性读取：本期新建的私有 System/AutoWithConsumer（含批量 System）可由有权用户原子消费一次；Custom、KMS、升级前存量、Public/SourceDeleted 副本或已展示的 Key 拒绝。解密失败不消费，响应丢失不恢复机会。响应仍为 Result:string，禁止持久化、日志记录及自动重试。其它类型沿用原契约。
     * @param req DescribeCloudNativeAPIGatewaySecretKeyValueRequest
     * @return DescribeCloudNativeAPIGatewaySecretKeyValueResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewaySecretKeyValueResponse DescribeCloudNativeAPIGatewaySecretKeyValue(DescribeCloudNativeAPIGatewaySecretKeyValueRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewaySecretKeyValue", DescribeCloudNativeAPIGatewaySecretKeyValueResponse.class);
    }

    /**
     *从 RuntimeEventLog 对应 CLS 主题同步导出审核记录，需先开启投递。单次最多 1000 条，可选择 csv（默认）或 json；Result.Content 是 Base64 编码文件内容，不是下载链接。Truncated=true 时可能还有更多记录，请缩小时间范围分别导出。

本产品为 cngw，版本为 2023-04-18。公共参数及签名按云 API 规范配置；在 API Explorer 选择目标环境，示例正文仅为业务参数，中文诊断示例以公共参数 Language=zh-CN 为前提。响应业务字段统一位于 Response.Result，Response.RequestId 为云 API 请求 ID；HTTP 成功不代表 Result.Success=true。示例 ID、域名和鉴权值均为占位内容，须替换为实际值。
     * @param req ExportAIGWCustomGuardrailHitsRequest
     * @return ExportAIGWCustomGuardrailHitsResponse
     * @throws TencentCloudSDKException
     */
    public ExportAIGWCustomGuardrailHitsResponse ExportAIGWCustomGuardrailHits(ExportAIGWCustomGuardrailHitsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ExportAIGWCustomGuardrailHits", ExportAIGWCustomGuardrailHitsResponse.class);
    }

    /**
     *修改自定义安全服务策略。支持按方向审核、外部鉴权、送审窗口与优先级。3.9.9 起每个资源每项能力合计最多绑定 50 条策略，PII 按日志和转发分别计数。相同资源与策略重复绑定不重复占用。超过上限返回 LimitExceeded.LimitExceeded。
     * @param req ModifyAIGWCustomGuardrailPolicyRequest
     * @return ModifyAIGWCustomGuardrailPolicyResponse
     * @throws TencentCloudSDKException
     */
    public ModifyAIGWCustomGuardrailPolicyResponse ModifyAIGWCustomGuardrailPolicy(ModifyAIGWCustomGuardrailPolicyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyAIGWCustomGuardrailPolicy", ModifyAIGWCustomGuardrailPolicyResponse.class);
    }

    /**
     *为指定模型 API 启用、更新或关闭 IP 黑白名单。启用时须提供名单类型和 IP 地址列表。每次请求整体覆盖原配置。
     * @param req ModifyAIGWLLMModelAPIIPRestrictionRequest
     * @return ModifyAIGWLLMModelAPIIPRestrictionResponse
     * @throws TencentCloudSDKException
     */
    public ModifyAIGWLLMModelAPIIPRestrictionResponse ModifyAIGWLLMModelAPIIPRestriction(ModifyAIGWLLMModelAPIIPRestrictionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyAIGWLLMModelAPIIPRestriction", ModifyAIGWLLMModelAPIIPRestrictionResponse.class);
    }

    /**
     *修改AI网关模型访问组。
     * @param req ModifyAIGWMAGRequest
     * @return ModifyAIGWMAGResponse
     * @throws TencentCloudSDKException
     */
    public ModifyAIGWMAGResponse ModifyAIGWMAG(ModifyAIGWMAGRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyAIGWMAG", ModifyAIGWMAGResponse.class);
    }

    /**
     *修改云原生API网关实例基础信息
     * @param req ModifyCloudNativeAPIGatewayRequest
     * @return ModifyCloudNativeAPIGatewayResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCloudNativeAPIGatewayResponse ModifyCloudNativeAPIGateway(ModifyCloudNativeAPIGatewayRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCloudNativeAPIGateway", ModifyCloudNativeAPIGatewayResponse.class);
    }

    /**
     *修改AI网关配额

根据规则 Id 修改，不能更换资源绑定。除 GatewayId、Id 外均可选；仅停用时可清理失效组规则。ConsumerGroup 只支持 Reject，修改规则不强校验上下级分配预算。
     * @param req ModifyCloudNativeAPIGatewayAIQuotaRequest
     * @return ModifyCloudNativeAPIGatewayAIQuotaResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCloudNativeAPIGatewayAIQuotaResponse ModifyCloudNativeAPIGatewayAIQuota(ModifyCloudNativeAPIGatewayAIQuotaRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCloudNativeAPIGatewayAIQuota", ModifyCloudNativeAPIGatewayAIQuotaResponse.class);
    }

    /**
     *修改云原生网关AI服务来源
     * @param req ModifyCloudNativeAPIGatewayAIServiceSourceRequest
     * @return ModifyCloudNativeAPIGatewayAIServiceSourceResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCloudNativeAPIGatewayAIServiceSourceResponse ModifyCloudNativeAPIGatewayAIServiceSource(ModifyCloudNativeAPIGatewayAIServiceSourceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCloudNativeAPIGatewayAIServiceSource", ModifyCloudNativeAPIGatewayAIServiceSourceResponse.class);
    }

    /**
     *本接口用于更新云原生API网关中的SSL/TLS证书。支持两种证书来源：
- SSL平台证书（ssl）：通过指定CertId更新，证书由SSL证书平台统一管理
- 自定义证书（native）：通过直接上传证书私钥（Key）和证书PEM内容（Crt）进行更新

更新证书后，网关会自动加载新证书配置，已有路由的HTTPS配置不受影响。如需修改证书的绑定域名或名称，请使用UpdateCloudNativeAPIGatewayCertificateInfo接口。
     * @param req ModifyCloudNativeAPIGatewayCertificateRequest
     * @return ModifyCloudNativeAPIGatewayCertificateResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCloudNativeAPIGatewayCertificateResponse ModifyCloudNativeAPIGatewayCertificate(ModifyCloudNativeAPIGatewayCertificateRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCloudNativeAPIGatewayCertificate", ModifyCloudNativeAPIGatewayCertificateResponse.class);
    }

    /**
     *修改AI网关消费者
     * @param req ModifyCloudNativeAPIGatewayConsumerRequest
     * @return ModifyCloudNativeAPIGatewayConsumerResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCloudNativeAPIGatewayConsumerResponse ModifyCloudNativeAPIGatewayConsumer(ModifyCloudNativeAPIGatewayConsumerRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCloudNativeAPIGatewayConsumer", ModifyCloudNativeAPIGatewayConsumerResponse.class);
    }

    /**
     *修改消费者组。
     * @param req ModifyCloudNativeAPIGatewayConsumerGroupRequest
     * @return ModifyCloudNativeAPIGatewayConsumerGroupResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCloudNativeAPIGatewayConsumerGroupResponse ModifyCloudNativeAPIGatewayConsumerGroup(ModifyCloudNativeAPIGatewayConsumerGroupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCloudNativeAPIGatewayConsumerGroup", ModifyCloudNativeAPIGatewayConsumerGroupResponse.class);
    }

    /**
     *修改 LLM 模型 API。AUTO 智能路由可通过 ModelServiceRoute.AutoRouteConfig.CompressionEnabled 开启智能压缩，要求 Chat 场景、网关不低于 3.9.9 且具备上下文压缩能力。CompressionStatus、CompressionError 为只读查询字段，提交时忽略。敏感信息路由可通过 SensitiveWordRoute.PolicyIds 引用已启用且覆盖该模型 API 的内容安全策略。
     * @param req ModifyCloudNativeAPIGatewayLLMModelAPIRequest
     * @return ModifyCloudNativeAPIGatewayLLMModelAPIResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCloudNativeAPIGatewayLLMModelAPIResponse ModifyCloudNativeAPIGatewayLLMModelAPI(ModifyCloudNativeAPIGatewayLLMModelAPIRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCloudNativeAPIGatewayLLMModelAPI", ModifyCloudNativeAPIGatewayLLMModelAPIResponse.class);
    }

    /**
     *修改 LLM 模型单价配置
     * @param req ModifyCloudNativeAPIGatewayLLMModelPriceRequest
     * @return ModifyCloudNativeAPIGatewayLLMModelPriceResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCloudNativeAPIGatewayLLMModelPriceResponse ModifyCloudNativeAPIGatewayLLMModelPrice(ModifyCloudNativeAPIGatewayLLMModelPriceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCloudNativeAPIGatewayLLMModelPrice", ModifyCloudNativeAPIGatewayLLMModelPriceResponse.class);
    }

    /**
     *更新指定网关实例内的 LLM 模型服务，可调整该服务向上游请求压缩响应的协商方式。
     * @param req ModifyCloudNativeAPIGatewayLLMModelServiceRequest
     * @return ModifyCloudNativeAPIGatewayLLMModelServiceResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCloudNativeAPIGatewayLLMModelServiceResponse ModifyCloudNativeAPIGatewayLLMModelService(ModifyCloudNativeAPIGatewayLLMModelServiceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCloudNativeAPIGatewayLLMModelService", ModifyCloudNativeAPIGatewayLLMModelServiceResponse.class);
    }

    /**
     *编辑配置参数改写规则
     * @param req ModifyCloudNativeAPIGatewayLLMParamRewritesV2Request
     * @return ModifyCloudNativeAPIGatewayLLMParamRewritesV2Response
     * @throws TencentCloudSDKException
     */
    public ModifyCloudNativeAPIGatewayLLMParamRewritesV2Response ModifyCloudNativeAPIGatewayLLMParamRewritesV2(ModifyCloudNativeAPIGatewayLLMParamRewritesV2Request req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCloudNativeAPIGatewayLLMParamRewritesV2", ModifyCloudNativeAPIGatewayLLMParamRewritesV2Response.class);
    }

    /**
     *上传插件前置操作，获取COS相关信息
     * @param req ModifyCloudNativeAPIGatewayMCPRouteRequest
     * @return ModifyCloudNativeAPIGatewayMCPRouteResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCloudNativeAPIGatewayMCPRouteResponse ModifyCloudNativeAPIGatewayMCPRoute(ModifyCloudNativeAPIGatewayMCPRouteRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCloudNativeAPIGatewayMCPRoute", ModifyCloudNativeAPIGatewayMCPRouteResponse.class);
    }

    /**
     *上传插件前置操作，获取COS相关信息
     * @param req ModifyCloudNativeAPIGatewayMCPRouteStatusRequest
     * @return ModifyCloudNativeAPIGatewayMCPRouteStatusResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCloudNativeAPIGatewayMCPRouteStatusResponse ModifyCloudNativeAPIGatewayMCPRouteStatus(ModifyCloudNativeAPIGatewayMCPRouteStatusRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCloudNativeAPIGatewayMCPRouteStatus", ModifyCloudNativeAPIGatewayMCPRouteStatusResponse.class);
    }

    /**
     *修改MCP服务配置
     * @param req ModifyCloudNativeAPIGatewayMCPServerRequest
     * @return ModifyCloudNativeAPIGatewayMCPServerResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCloudNativeAPIGatewayMCPServerResponse ModifyCloudNativeAPIGatewayMCPServer(ModifyCloudNativeAPIGatewayMCPServerRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCloudNativeAPIGatewayMCPServer", ModifyCloudNativeAPIGatewayMCPServerResponse.class);
    }

    /**
     *修改 MCP Server ACL
     * @param req ModifyCloudNativeAPIGatewayMCPServerACLRequest
     * @return ModifyCloudNativeAPIGatewayMCPServerACLResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCloudNativeAPIGatewayMCPServerACLResponse ModifyCloudNativeAPIGatewayMCPServerACL(ModifyCloudNativeAPIGatewayMCPServerACLRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCloudNativeAPIGatewayMCPServerACL", ModifyCloudNativeAPIGatewayMCPServerACLResponse.class);
    }

    /**
     *修改 MCP Server 的认证配置
     * @param req ModifyCloudNativeAPIGatewayMCPServerAuthRequest
     * @return ModifyCloudNativeAPIGatewayMCPServerAuthResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCloudNativeAPIGatewayMCPServerAuthResponse ModifyCloudNativeAPIGatewayMCPServerAuth(ModifyCloudNativeAPIGatewayMCPServerAuthRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCloudNativeAPIGatewayMCPServerAuth", ModifyCloudNativeAPIGatewayMCPServerAuthResponse.class);
    }

    /**
     *创建AI 网关MCP Server
     * @param req ModifyCloudNativeAPIGatewayMCPServerStatusRequest
     * @return ModifyCloudNativeAPIGatewayMCPServerStatusResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCloudNativeAPIGatewayMCPServerStatusResponse ModifyCloudNativeAPIGatewayMCPServerStatus(ModifyCloudNativeAPIGatewayMCPServerStatusRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCloudNativeAPIGatewayMCPServerStatus", ModifyCloudNativeAPIGatewayMCPServerStatusResponse.class);
    }

    /**
     *修改AI网关MCP Tool
     * @param req ModifyCloudNativeAPIGatewayMCPToolRequest
     * @return ModifyCloudNativeAPIGatewayMCPToolResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCloudNativeAPIGatewayMCPToolResponse ModifyCloudNativeAPIGatewayMCPTool(ModifyCloudNativeAPIGatewayMCPToolRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCloudNativeAPIGatewayMCPTool", ModifyCloudNativeAPIGatewayMCPToolResponse.class);
    }

    /**
     *修改 MCP Server Tool ACL
     * @param req ModifyCloudNativeAPIGatewayMCPToolACLRequest
     * @return ModifyCloudNativeAPIGatewayMCPToolACLResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCloudNativeAPIGatewayMCPToolACLResponse ModifyCloudNativeAPIGatewayMCPToolACL(ModifyCloudNativeAPIGatewayMCPToolACLRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCloudNativeAPIGatewayMCPToolACL", ModifyCloudNativeAPIGatewayMCPToolACLResponse.class);
    }

    /**
     *修改MCP Tool分组的信息
     * @param req ModifyCloudNativeAPIGatewayMCPToolGroupRequest
     * @return ModifyCloudNativeAPIGatewayMCPToolGroupResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCloudNativeAPIGatewayMCPToolGroupResponse ModifyCloudNativeAPIGatewayMCPToolGroup(ModifyCloudNativeAPIGatewayMCPToolGroupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCloudNativeAPIGatewayMCPToolGroup", ModifyCloudNativeAPIGatewayMCPToolGroupResponse.class);
    }

    /**
     *AI网关修改MCP Tool上下线状态
     * @param req ModifyCloudNativeAPIGatewayMCPToolStatusRequest
     * @return ModifyCloudNativeAPIGatewayMCPToolStatusResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCloudNativeAPIGatewayMCPToolStatusResponse ModifyCloudNativeAPIGatewayMCPToolStatus(ModifyCloudNativeAPIGatewayMCPToolStatusRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCloudNativeAPIGatewayMCPToolStatus", ModifyCloudNativeAPIGatewayMCPToolStatusResponse.class);
    }

    /**
     *修改AI网关密钥
【消费者批量自动分配 API Key｜修改：新增未完成批次保护，字段不变】目标密钥属于批次且对应项处于 Pending/Running/Reconciling 时，编辑返回 OperationDenied.BatchKeyPending，提示等待批次完成。其他情况继续原编辑校验和行为；原 GatewayId/SecretKeyId/Name/Description 不变，成功不新增业务 Result。
【消费者 API Key 有效期 v1.0.7】本接口仅修改名称/描述，Name 仍必填；不接受任意 Validity 字段（含 null），修改有效期请调用 ModifyAIGWConsumerSecretKeyValidity。
     * @param req ModifyCloudNativeAPIGatewaySecretKeyRequest
     * @return ModifyCloudNativeAPIGatewaySecretKeyResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCloudNativeAPIGatewaySecretKeyResponse ModifyCloudNativeAPIGatewaySecretKey(ModifyCloudNativeAPIGatewaySecretKeyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCloudNativeAPIGatewaySecretKey", ModifyCloudNativeAPIGatewaySecretKeyResponse.class);
    }

    /**
     *批量解除消费者与资源的授权关系
     * @param req RemoveAIGWAuthResourceFromConsumerRequest
     * @return RemoveAIGWAuthResourceFromConsumerResponse
     * @throws TencentCloudSDKException
     */
    public RemoveAIGWAuthResourceFromConsumerResponse RemoveAIGWAuthResourceFromConsumer(RemoveAIGWAuthResourceFromConsumerRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RemoveAIGWAuthResourceFromConsumer", RemoveAIGWAuthResourceFromConsumerResponse.class);
    }

    /**
     *解除消费者与指定资源的认证授权关系。
     * @param req RemoveAIGWConsumerAuthFromResourceRequest
     * @return RemoveAIGWConsumerAuthFromResourceResponse
     * @throws TencentCloudSDKException
     */
    public RemoveAIGWConsumerAuthFromResourceResponse RemoveAIGWConsumerAuthFromResource(RemoveAIGWConsumerAuthFromResourceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RemoveAIGWConsumerAuthFromResource", RemoveAIGWConsumerAuthFromResourceResponse.class);
    }

    /**
     *消费者组移除授权资源
     * @param req RemoveCloudNativeAPIGatewayAuthResourceFromConsumerGroupRequest
     * @return RemoveCloudNativeAPIGatewayAuthResourceFromConsumerGroupResponse
     * @throws TencentCloudSDKException
     */
    public RemoveCloudNativeAPIGatewayAuthResourceFromConsumerGroupResponse RemoveCloudNativeAPIGatewayAuthResourceFromConsumerGroup(RemoveCloudNativeAPIGatewayAuthResourceFromConsumerGroupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RemoveCloudNativeAPIGatewayAuthResourceFromConsumerGroup", RemoveCloudNativeAPIGatewayAuthResourceFromConsumerGroupResponse.class);
    }

    /**
     *从资源（模型 API / MCP Server）移除消费者组授权。
     * @param req RemoveCloudNativeAPIGatewayConsumerGroupAuthRequest
     * @return RemoveCloudNativeAPIGatewayConsumerGroupAuthResponse
     * @throws TencentCloudSDKException
     */
    public RemoveCloudNativeAPIGatewayConsumerGroupAuthResponse RemoveCloudNativeAPIGatewayConsumerGroupAuth(RemoveCloudNativeAPIGatewayConsumerGroupAuthRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RemoveCloudNativeAPIGatewayConsumerGroupAuth", RemoveCloudNativeAPIGatewayConsumerGroupAuthResponse.class);
    }

    /**
     *将消费者从消费者组移除。
     * @param req RemoveCloudNativeAPIGatewayConsumerInGroupRequest
     * @return RemoveCloudNativeAPIGatewayConsumerInGroupResponse
     * @throws TencentCloudSDKException
     */
    public RemoveCloudNativeAPIGatewayConsumerInGroupResponse RemoveCloudNativeAPIGatewayConsumerInGroup(RemoveCloudNativeAPIGatewayConsumerInGroupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RemoveCloudNativeAPIGatewayConsumerInGroup", RemoveCloudNativeAPIGatewayConsumerInGroupResponse.class);
    }

    /**
     *移除MCP Tool分组的Tools
     * @param req RemoveCloudNativeAPIGatewayToolsFromMCPToolGroupRequest
     * @return RemoveCloudNativeAPIGatewayToolsFromMCPToolGroupResponse
     * @throws TencentCloudSDKException
     */
    public RemoveCloudNativeAPIGatewayToolsFromMCPToolGroupResponse RemoveCloudNativeAPIGatewayToolsFromMCPToolGroup(RemoveCloudNativeAPIGatewayToolsFromMCPToolGroupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RemoveCloudNativeAPIGatewayToolsFromMCPToolGroup", RemoveCloudNativeAPIGatewayToolsFromMCPToolGroupResponse.class);
    }

    /**
     *修改云原生智能网关MCP Tool
     * @param req RollbackCloudNativeAPIGatewayMCPToolVersionRequest
     * @return RollbackCloudNativeAPIGatewayMCPToolVersionResponse
     * @throws TencentCloudSDKException
     */
    public RollbackCloudNativeAPIGatewayMCPToolVersionResponse RollbackCloudNativeAPIGatewayMCPToolVersion(RollbackCloudNativeAPIGatewayMCPToolVersionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RollbackCloudNativeAPIGatewayMCPToolVersion", RollbackCloudNativeAPIGatewayMCPToolVersionResponse.class);
    }

    /**
     *解绑密钥
【消费者批量自动分配 API Key｜修改：新增未完成批次保护，字段不变】目标密钥属于批次且对应项处于 Pending/Running/Reconciling 时，解绑返回 OperationDenied.BatchKeyPending。完成后继续原解绑；原 GatewayId/SecretKeyId/ResourceType/ResourceIds 不变，成功不新增业务 Result。解绑不改写批次历史成功，
【消费者 API Key 有效期 v1.0.7】解绑保留 Key 的有效期和提醒配置，不重置一次性明文展示状态。批次历史成功不改写；批次查询仅脱敏，IncludeSecretValues=true 已停用。
     * @param req UnbindCloudNativeAPIGatewaySecretKeyRequest
     * @return UnbindCloudNativeAPIGatewaySecretKeyResponse
     * @throws TencentCloudSDKException
     */
    public UnbindCloudNativeAPIGatewaySecretKeyResponse UnbindCloudNativeAPIGatewaySecretKey(UnbindCloudNativeAPIGatewaySecretKeyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UnbindCloudNativeAPIGatewaySecretKey", UnbindCloudNativeAPIGatewaySecretKeyResponse.class);
    }

    /**
     *批量导入从OpenAPI文件中解析的MCP Tools
     * @param req UpdateCloudNativeAPIGatewayMCPToolsRequest
     * @return UpdateCloudNativeAPIGatewayMCPToolsResponse
     * @throws TencentCloudSDKException
     */
    public UpdateCloudNativeAPIGatewayMCPToolsResponse UpdateCloudNativeAPIGatewayMCPTools(UpdateCloudNativeAPIGatewayMCPToolsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateCloudNativeAPIGatewayMCPTools", UpdateCloudNativeAPIGatewayMCPToolsResponse.class);
    }

}
