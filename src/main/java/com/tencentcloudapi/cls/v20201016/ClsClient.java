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
package com.tencentcloudapi.cls.v20201016;

import java.lang.reflect.Type;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.tencentcloudapi.common.exception.TencentCloudSDKException;
import com.tencentcloudapi.common.AbstractClient;
import com.tencentcloudapi.common.profile.ClientProfile;
import com.tencentcloudapi.common.JsonResponseModel;
import com.tencentcloudapi.common.Credential;
import com.tencentcloudapi.cls.v20201016.models.*;

public class ClsClient extends AbstractClient{
    private static String endpoint = "cls.tencentcloudapi.com";
    private static String service = "cls";
    private static String version = "2020-10-16";

    public ClsClient(Credential credential, String region) {
        this(credential, region, new ClientProfile());
    }

    public ClsClient(Credential credential, String region, ClientProfile profile) {
        super(ClsClient.endpoint, ClsClient.version, credential, region, profile);
    }

    /**
     *用于添加机器组信息
     * @param req AddMachineGroupInfoRequest
     * @return AddMachineGroupInfoResponse
     * @throws TencentCloudSDKException
     */
    public AddMachineGroupInfoResponse AddMachineGroupInfo(AddMachineGroupInfoRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "AddMachineGroupInfo", AddMachineGroupInfoResponse.class);
    }

    /**
     *应用采集配置到指定机器组
     * @param req ApplyConfigToMachineGroupRequest
     * @return ApplyConfigToMachineGroupResponse
     * @throws TencentCloudSDKException
     */
    public ApplyConfigToMachineGroupResponse ApplyConfigToMachineGroup(ApplyConfigToMachineGroupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ApplyConfigToMachineGroup", ApplyConfigToMachineGroupResponse.class);
    }

    /**
     *取消重建索引任务
     * @param req CancelRebuildIndexTaskRequest
     * @return CancelRebuildIndexTaskResponse
     * @throws TencentCloudSDKException
     */
    public CancelRebuildIndexTaskResponse CancelRebuildIndexTask(CancelRebuildIndexTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CancelRebuildIndexTask", CancelRebuildIndexTaskResponse.class);
    }

    /**
     *调用接口，发起一次对话请求。
本接口支持智能生成检索分析语句等日志服务AI功能。
⚠️注意：通过SSE流式调用此接口时，请务必设置请求域名（Endpoint）为 cls.ai.tencentcloudapi.com (VPC内网环境可配置 cls.ai.internal.tencentcloudapi.com）。
     * @param req ChatCompletionsRequest
     * @return ChatCompletionsResponse
     * @throws TencentCloudSDKException
     */
    public ChatCompletionsResponse ChatCompletions(ChatCompletionsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ChatCompletions", ChatCompletionsResponse.class);
    }

    /**
     *本接口用于数据加工DSL函数的语法校验。
     * @param req CheckFunctionRequest
     * @return CheckFunctionResponse
     * @throws TencentCloudSDKException
     */
    public CheckFunctionResponse CheckFunction(CheckFunctionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CheckFunction", CheckFunctionResponse.class);
    }

    /**
     *本接口用于校验Kafka服务集群是否可以正常访问
     * @param req CheckRechargeKafkaServerRequest
     * @return CheckRechargeKafkaServerResponse
     * @throws TencentCloudSDKException
     */
    public CheckRechargeKafkaServerResponse CheckRechargeKafkaServer(CheckRechargeKafkaServerRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CheckRechargeKafkaServer", CheckRechargeKafkaServerResponse.class);
    }

    /**
     *关闭Kafka协议消费
     * @param req CloseKafkaConsumerRequest
     * @return CloseKafkaConsumerResponse
     * @throws TencentCloudSDKException
     */
    public CloseKafkaConsumerResponse CloseKafkaConsumer(CloseKafkaConsumerRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CloseKafkaConsumer", CloseKafkaConsumerResponse.class);
    }

    /**
     *提交消费点位
     * @param req CommitConsumerOffsetsRequest
     * @return CommitConsumerOffsetsResponse
     * @throws TencentCloudSDKException
     */
    public CommitConsumerOffsetsResponse CommitConsumerOffsets(CommitConsumerOffsetsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CommitConsumerOffsets", CommitConsumerOffsetsResponse.class);
    }

    /**
     *本接口用于创建Agent应用
     * @param req CreateAgentApplicationRequest
     * @return CreateAgentApplicationResponse
     * @throws TencentCloudSDKException
     */
    public CreateAgentApplicationResponse CreateAgentApplication(CreateAgentApplicationRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateAgentApplication", CreateAgentApplicationResponse.class);
    }

    /**
     *本接口用于创建告警策略。
     * @param req CreateAlarmRequest
     * @return CreateAlarmResponse
     * @throws TencentCloudSDKException
     */
    public CreateAlarmResponse CreateAlarm(CreateAlarmRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateAlarm", CreateAlarmResponse.class);
    }

    /**
     *该接口用于创建通知渠道组，提供两种配置模式，二选一：
1，简易模式，提供最基本的通知渠道功能。需填写如下参数：
- Type
- NoticeReceivers
- WebCallbacks

2，高级模式，在简易模式基础上，支持设定规则，为不同类型的告警分别设定通知渠道，并支持告警升级功能。需填写如下参数：
- NoticeRules
     * @param req CreateAlarmNoticeRequest
     * @return CreateAlarmNoticeResponse
     * @throws TencentCloudSDKException
     */
    public CreateAlarmNoticeResponse CreateAlarmNotice(CreateAlarmNoticeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateAlarmNotice", CreateAlarmNoticeResponse.class);
    }

    /**
     *该接口用于创建告警屏蔽规则。
     * @param req CreateAlarmShieldRequest
     * @return CreateAlarmShieldResponse
     * @throws TencentCloudSDKException
     */
    public CreateAlarmShieldResponse CreateAlarmShield(CreateAlarmShieldRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateAlarmShield", CreateAlarmShieldResponse.class);
    }

    /**
     *本接口用于创建API Key
     * @param req CreateApiKeyRequest
     * @return CreateApiKeyResponse
     * @throws TencentCloudSDKException
     */
    public CreateApiKeyResponse CreateApiKey(CreateApiKeyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateApiKey", CreateApiKeyResponse.class);
    }

    /**
     *新建CLS投递任务
     * @param req CreateCLSDeliverTaskRequest
     * @return CreateCLSDeliverTaskResponse
     * @throws TencentCloudSDKException
     */
    public CreateCLSDeliverTaskResponse CreateCLSDeliverTask(CreateCLSDeliverTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateCLSDeliverTask", CreateCLSDeliverTaskResponse.class);
    }

    /**
     *内部云产品接入使用相关接口
     * @param req CreateCloudProductLogCollectionRequest
     * @return CreateCloudProductLogCollectionResponse
     * @throws TencentCloudSDKException
     */
    public CreateCloudProductLogCollectionResponse CreateCloudProductLogCollection(CreateCloudProductLogCollectionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateCloudProductLogCollection", CreateCloudProductLogCollectionResponse.class);
    }

    /**
     *创建采集规则配置
     * @param req CreateConfigRequest
     * @return CreateConfigResponse
     * @throws TencentCloudSDKException
     */
    public CreateConfigResponse CreateConfig(CreateConfigRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateConfig", CreateConfigResponse.class);
    }

    /**
     *本接口用于创建特殊采集配置任务，特殊采集配置应用于自建K8S环境的采集Agent
     * @param req CreateConfigExtraRequest
     * @return CreateConfigExtraResponse
     * @throws TencentCloudSDKException
     */
    public CreateConfigExtraResponse CreateConfigExtra(CreateConfigExtraRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateConfigExtra", CreateConfigExtraResponse.class);
    }

    /**
     *本接口用于创建DataSight控制台
     * @param req CreateConsoleRequest
     * @return CreateConsoleResponse
     * @throws TencentCloudSDKException
     */
    public CreateConsoleResponse CreateConsole(CreateConsoleRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateConsole", CreateConsoleResponse.class);
    }

    /**
     *创建控制台分享
     * @param req CreateConsoleSharingRequest
     * @return CreateConsoleSharingResponse
     * @throws TencentCloudSDKException
     */
    public CreateConsoleSharingResponse CreateConsoleSharing(CreateConsoleSharingRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateConsoleSharing", CreateConsoleSharingResponse.class);
    }

    /**
     *本接口用于创建投递CKafka任务
     * @param req CreateConsumerRequest
     * @return CreateConsumerResponse
     * @throws TencentCloudSDKException
     */
    public CreateConsumerResponse CreateConsumer(CreateConsumerRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateConsumer", CreateConsumerResponse.class);
    }

    /**
     *消费组心跳
     * @param req CreateConsumerGroupRequest
     * @return CreateConsumerGroupResponse
     * @throws TencentCloudSDKException
     */
    public CreateConsumerGroupResponse CreateConsumerGroup(CreateConsumerGroupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateConsumerGroup", CreateConsumerGroupResponse.class);
    }

    /**
     *本接口用于创建cos导入任务
     * @param req CreateCosRechargeRequest
     * @return CreateCosRechargeResponse
     * @throws TencentCloudSDKException
     */
    public CreateCosRechargeResponse CreateCosRecharge(CreateCosRechargeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateCosRecharge", CreateCosRechargeResponse.class);
    }

    /**
     *本接口用于创建仪表盘
     * @param req CreateDashboardRequest
     * @return CreateDashboardResponse
     * @throws TencentCloudSDKException
     */
    public CreateDashboardResponse CreateDashboard(CreateDashboardRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateDashboard", CreateDashboardResponse.class);
    }

    /**
     *此接口用于创建仪表盘订阅
     * @param req CreateDashboardSubscribeRequest
     * @return CreateDashboardSubscribeResponse
     * @throws TencentCloudSDKException
     */
    public CreateDashboardSubscribeResponse CreateDashboardSubscribe(CreateDashboardSubscribeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateDashboardSubscribe", CreateDashboardSubscribeResponse.class);
    }

    /**
     *本接口用于创建数据加工任务。
     * @param req CreateDataTransformRequest
     * @return CreateDataTransformResponse
     * @throws TencentCloudSDKException
     */
    public CreateDataTransformResponse CreateDataTransform(CreateDataTransformRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateDataTransform", CreateDataTransformResponse.class);
    }

    /**
     *本接口用于创建投递SCF任务
     * @param req CreateDeliverCloudFunctionRequest
     * @return CreateDeliverCloudFunctionResponse
     * @throws TencentCloudSDKException
     */
    public CreateDeliverCloudFunctionResponse CreateDeliverCloudFunction(CreateDeliverCloudFunctionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateDeliverCloudFunction", CreateDeliverCloudFunctionResponse.class);
    }

    /**
     *创建DLC投递任务
     * @param req CreateDlcDeliverRequest
     * @return CreateDlcDeliverResponse
     * @throws TencentCloudSDKException
     */
    public CreateDlcDeliverResponse CreateDlcDeliver(CreateDlcDeliverRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateDlcDeliver", CreateDlcDeliverResponse.class);
    }

    /**
     *创建es导入配置
     * @param req CreateEsRechargeRequest
     * @return CreateEsRechargeResponse
     * @throws TencentCloudSDKException
     */
    public CreateEsRechargeResponse CreateEsRecharge(CreateEsRechargeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateEsRecharge", CreateEsRechargeResponse.class);
    }

    /**
     *本接口仅创建下载任务。任务返回的下载地址，请用户调用[DescribeExports](https://cloud.tencent.com/document/product/614/56449)查看任务列表，其中有下载地址CosPath参数。
     * @param req CreateExportRequest
     * @return CreateExportResponse
     * @throws TencentCloudSDKException
     */
    public CreateExportResponse CreateExport(CreateExportRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateExport", CreateExportResponse.class);
    }

    /**
     *创建主机指标采集配置
     * @param req CreateHostMetricConfigRequest
     * @return CreateHostMetricConfigResponse
     * @throws TencentCloudSDKException
     */
    public CreateHostMetricConfigResponse CreateHostMetricConfig(CreateHostMetricConfigRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateHostMetricConfig", CreateHostMetricConfigResponse.class);
    }

    /**
     *本接口用于创建索引
     * @param req CreateIndexRequest
     * @return CreateIndexResponse
     * @throws TencentCloudSDKException
     */
    public CreateIndexResponse CreateIndex(CreateIndexRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateIndex", CreateIndexResponse.class);
    }

    /**
     *本接口用于创建Kafka数据订阅任务
     * @param req CreateKafkaRechargeRequest
     * @return CreateKafkaRechargeResponse
     * @throws TencentCloudSDKException
     */
    public CreateKafkaRechargeResponse CreateKafkaRecharge(CreateKafkaRechargeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateKafkaRecharge", CreateKafkaRechargeResponse.class);
    }

    /**
     *本接口用于创建日志集，返回新创建的日志集的 ID。
     * @param req CreateLogsetRequest
     * @return CreateLogsetResponse
     * @throws TencentCloudSDKException
     */
    public CreateLogsetResponse CreateLogset(CreateLogsetRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateLogset", CreateLogsetResponse.class);
    }

    /**
     *创建机器组
     * @param req CreateMachineGroupRequest
     * @return CreateMachineGroupResponse
     * @throws TencentCloudSDKException
     */
    public CreateMachineGroupResponse CreateMachineGroup(CreateMachineGroupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateMachineGroup", CreateMachineGroupResponse.class);
    }

    /**
     *创建指标采集配置
     * @param req CreateMetricConfigRequest
     * @return CreateMetricConfigResponse
     * @throws TencentCloudSDKException
     */
    public CreateMetricConfigResponse CreateMetricConfig(CreateMetricConfigRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateMetricConfig", CreateMetricConfigResponse.class);
    }

    /**
     *创建指标订阅配置
     * @param req CreateMetricSubscribeRequest
     * @return CreateMetricSubscribeResponse
     * @throws TencentCloudSDKException
     */
    public CreateMetricSubscribeResponse CreateMetricSubscribe(CreateMetricSubscribeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateMetricSubscribe", CreateMetricSubscribeResponse.class);
    }

    /**
     *创建网络应用
     * @param req CreateNetworkApplicationRequest
     * @return CreateNetworkApplicationResponse
     * @throws TencentCloudSDKException
     */
    public CreateNetworkApplicationResponse CreateNetworkApplication(CreateNetworkApplicationRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateNetworkApplication", CreateNetworkApplicationResponse.class);
    }

    /**
     *该接口用于创建通知内容。
     * @param req CreateNoticeContentRequest
     * @return CreateNoticeContentResponse
     * @throws TencentCloudSDKException
     */
    public CreateNoticeContentResponse CreateNoticeContent(CreateNoticeContentRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateNoticeContent", CreateNoticeContentResponse.class);
    }

    /**
     *创建重建索引任务
注意：
- 单个日志主题同时仅允许运行一个重建索引任务，单个日志主题最多同时拥有10个重建索引任务记录，需删除不再需要的任务记录后才能新建索引任务。
- 同一时间范围内的日志，仅允许重建一次索引，需删除之前的任务记录后才能再次重建。
- 删除重建索引任务记录将恢复重建索引前的索引数据。
- 所选时间范围对应日志写流量不能超出5TB。
- 重建索引时间范围以日志时间为准，日志上传时间与重建索引时间范围有超过1小时的偏差时（例如16:00上传了一条02:00的日志到 CLS，重建00:00～12:00的日志索引）不会被重建且后续无法进行检索。新上报一条日志到已经被重建的日志时间范围时，也不会被重建且后续无法进行检索。
     * @param req CreateRebuildIndexTaskRequest
     * @return CreateRebuildIndexTaskResponse
     * @throws TencentCloudSDKException
     */
    public CreateRebuildIndexTaskResponse CreateRebuildIndexTask(CreateRebuildIndexTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateRebuildIndexTask", CreateRebuildIndexTaskResponse.class);
    }

    /**
     *创建指标预聚合任务
     * @param req CreateRecordingRuleTaskRequest
     * @return CreateRecordingRuleTaskResponse
     * @throws TencentCloudSDKException
     */
    public CreateRecordingRuleTaskResponse CreateRecordingRuleTask(CreateRecordingRuleTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateRecordingRuleTask", CreateRecordingRuleTaskResponse.class);
    }

    /**
     *通过yaml文件创建指标预聚合任务
     * @param req CreateRecordingRuleYamlTaskRequest
     * @return CreateRecordingRuleYamlTaskResponse
     * @throws TencentCloudSDKException
     */
    public CreateRecordingRuleYamlTaskResponse CreateRecordingRuleYamlTask(CreateRecordingRuleYamlTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateRecordingRuleYamlTask", CreateRecordingRuleYamlTaskResponse.class);
    }

    /**
     *创建remote write投递任务
     * @param req CreateRemoteWriteTaskRequest
     * @return CreateRemoteWriteTaskResponse
     * @throws TencentCloudSDKException
     */
    public CreateRemoteWriteTaskResponse CreateRemoteWriteTask(CreateRemoteWriteTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateRemoteWriteTask", CreateRemoteWriteTaskResponse.class);
    }

    /**
     *创建工作区。
     * @param req CreateResourceGraphRequest
     * @return CreateResourceGraphResponse
     * @throws TencentCloudSDKException
     */
    public CreateResourceGraphResponse CreateResourceGraph(CreateResourceGraphRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateResourceGraph", CreateResourceGraphResponse.class);
    }

    /**
     *接入指定云产品。EBPF 类产品需提供 EBPFCollectRule，API 类产品仅需 Product。
     * @param req CreateResourceGraphProductIngestTaskRequest
     * @return CreateResourceGraphProductIngestTaskResponse
     * @throws TencentCloudSDKException
     */
    public CreateResourceGraphProductIngestTaskResponse CreateResourceGraphProductIngestTask(CreateResourceGraphProductIngestTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateResourceGraphProductIngestTask", CreateResourceGraphProductIngestTaskResponse.class);
    }

    /**
     *本接口用于创建aws导入任务
     * @param req CreateS3RechargeRequest
     * @return CreateS3RechargeResponse
     * @throws TencentCloudSDKException
     */
    public CreateS3RechargeResponse CreateS3Recharge(CreateS3RechargeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateS3Recharge", CreateS3RechargeResponse.class);
    }

    /**
     *本接口用于创建定时SQL分析任务
     * @param req CreateScheduledSqlRequest
     * @return CreateScheduledSqlResponse
     * @throws TencentCloudSDKException
     */
    public CreateScheduledSqlResponse CreateScheduledSql(CreateScheduledSqlRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateScheduledSql", CreateScheduledSqlResponse.class);
    }

    /**
     *新建查询视图
     * @param req CreateSearchViewRequest
     * @return CreateSearchViewResponse
     * @throws TencentCloudSDKException
     */
    public CreateSearchViewResponse CreateSearchView(CreateSearchViewRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateSearchView", CreateSearchViewResponse.class);
    }

    /**
     *新建投递到COS的任务，【！！！注意】使用此接口，需要检查是否配置了投递COS的角色和权限。如果没有配置，请参考文档投递权限查看和配置https://cloud.tencent.com/document/product/614/71623。
     * @param req CreateShipperRequest
     * @return CreateShipperResponse
     * @throws TencentCloudSDKException
     */
    public CreateShipperResponse CreateShipper(CreateShipperRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateShipper", CreateShipperResponse.class);
    }

    /**
     *创建Splunk投递任务
     * @param req CreateSplunkDeliverRequest
     * @return CreateSplunkDeliverResponse
     * @throws TencentCloudSDKException
     */
    public CreateSplunkDeliverResponse CreateSplunkDeliver(CreateSplunkDeliverRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateSplunkDeliver", CreateSplunkDeliverResponse.class);
    }

    /**
     *本接口用于创建日志或指标主题。
     * @param req CreateTopicRequest
     * @return CreateTopicResponse
     * @throws TencentCloudSDKException
     */
    public CreateTopicResponse CreateTopic(CreateTopicRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateTopic", CreateTopicResponse.class);
    }

    /**
     *该接口用于创建告警渠道回调配置。
     * @param req CreateWebCallbackRequest
     * @return CreateWebCallbackResponse
     * @throws TencentCloudSDKException
     */
    public CreateWebCallbackResponse CreateWebCallback(CreateWebCallbackRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateWebCallback", CreateWebCallbackResponse.class);
    }

    /**
     *本接口用于删除Agent应用
     * @param req DeleteAgentApplicationRequest
     * @return DeleteAgentApplicationResponse
     * @throws TencentCloudSDKException
     */
    public DeleteAgentApplicationResponse DeleteAgentApplication(DeleteAgentApplicationRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteAgentApplication", DeleteAgentApplicationResponse.class);
    }

    /**
     *本接口用于删除告警策略。
     * @param req DeleteAlarmRequest
     * @return DeleteAlarmResponse
     * @throws TencentCloudSDKException
     */
    public DeleteAlarmResponse DeleteAlarm(DeleteAlarmRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteAlarm", DeleteAlarmResponse.class);
    }

    /**
     *该接口用于删除通知渠道组
     * @param req DeleteAlarmNoticeRequest
     * @return DeleteAlarmNoticeResponse
     * @throws TencentCloudSDKException
     */
    public DeleteAlarmNoticeResponse DeleteAlarmNotice(DeleteAlarmNoticeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteAlarmNotice", DeleteAlarmNoticeResponse.class);
    }

    /**
     *该接口用于删除告警屏蔽规则。当告警屏蔽规则在生效中或者是在失效中，无法被删除
     * @param req DeleteAlarmShieldRequest
     * @return DeleteAlarmShieldResponse
     * @throws TencentCloudSDKException
     */
    public DeleteAlarmShieldResponse DeleteAlarmShield(DeleteAlarmShieldRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteAlarmShield", DeleteAlarmShieldResponse.class);
    }

    /**
     *本接口用于删除API Key
     * @param req DeleteApiKeyRequest
     * @return DeleteApiKeyResponse
     * @throws TencentCloudSDKException
     */
    public DeleteApiKeyResponse DeleteApiKey(DeleteApiKeyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteApiKey", DeleteApiKeyResponse.class);
    }

    /**
     *删除CLS投递任务
     * @param req DeleteCLSDeliverTaskRequest
     * @return DeleteCLSDeliverTaskResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCLSDeliverTaskResponse DeleteCLSDeliverTask(DeleteCLSDeliverTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCLSDeliverTask", DeleteCLSDeliverTaskResponse.class);
    }

    /**
     *内部云产品接入使用相关接口
     * @param req DeleteCloudProductLogCollectionRequest
     * @return DeleteCloudProductLogCollectionResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCloudProductLogCollectionResponse DeleteCloudProductLogCollection(DeleteCloudProductLogCollectionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCloudProductLogCollection", DeleteCloudProductLogCollectionResponse.class);
    }

    /**
     *删除采集规则配置
     * @param req DeleteConfigRequest
     * @return DeleteConfigResponse
     * @throws TencentCloudSDKException
     */
    public DeleteConfigResponse DeleteConfig(DeleteConfigRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteConfig", DeleteConfigResponse.class);
    }

    /**
     *本接口用于删除特殊采集规则配置，特殊采集配置应用于自建K8S环境的采集Agent
     * @param req DeleteConfigExtraRequest
     * @return DeleteConfigExtraResponse
     * @throws TencentCloudSDKException
     */
    public DeleteConfigExtraResponse DeleteConfigExtra(DeleteConfigExtraRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteConfigExtra", DeleteConfigExtraResponse.class);
    }

    /**
     *删除应用到机器组的采集配置
     * @param req DeleteConfigFromMachineGroupRequest
     * @return DeleteConfigFromMachineGroupResponse
     * @throws TencentCloudSDKException
     */
    public DeleteConfigFromMachineGroupResponse DeleteConfigFromMachineGroup(DeleteConfigFromMachineGroupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteConfigFromMachineGroup", DeleteConfigFromMachineGroupResponse.class);
    }

    /**
     *本接口用于删除DataSight控制台
     * @param req DeleteConsoleRequest
     * @return DeleteConsoleResponse
     * @throws TencentCloudSDKException
     */
    public DeleteConsoleResponse DeleteConsole(DeleteConsoleRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteConsole", DeleteConsoleResponse.class);
    }

    /**
     *删除控制台分享
     * @param req DeleteConsoleSharingRequest
     * @return DeleteConsoleSharingResponse
     * @throws TencentCloudSDKException
     */
    public DeleteConsoleSharingResponse DeleteConsoleSharing(DeleteConsoleSharingRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteConsoleSharing", DeleteConsoleSharingResponse.class);
    }

    /**
     *删除投递Ckafka任务
     * @param req DeleteConsumerRequest
     * @return DeleteConsumerResponse
     * @throws TencentCloudSDKException
     */
    public DeleteConsumerResponse DeleteConsumer(DeleteConsumerRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteConsumer", DeleteConsumerResponse.class);
    }

    /**
     *删除消费组
     * @param req DeleteConsumerGroupRequest
     * @return DeleteConsumerGroupResponse
     * @throws TencentCloudSDKException
     */
    public DeleteConsumerGroupResponse DeleteConsumerGroup(DeleteConsumerGroupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteConsumerGroup", DeleteConsumerGroupResponse.class);
    }

    /**
     *本接口用于删除cos导入任务
     * @param req DeleteCosRechargeRequest
     * @return DeleteCosRechargeResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCosRechargeResponse DeleteCosRecharge(DeleteCosRechargeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCosRecharge", DeleteCosRechargeResponse.class);
    }

    /**
     *本接口用于删除仪表盘
     * @param req DeleteDashboardRequest
     * @return DeleteDashboardResponse
     * @throws TencentCloudSDKException
     */
    public DeleteDashboardResponse DeleteDashboard(DeleteDashboardRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteDashboard", DeleteDashboardResponse.class);
    }

    /**
     *此接口用于删除仪表盘订阅
     * @param req DeleteDashboardSubscribeRequest
     * @return DeleteDashboardSubscribeResponse
     * @throws TencentCloudSDKException
     */
    public DeleteDashboardSubscribeResponse DeleteDashboardSubscribe(DeleteDashboardSubscribeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteDashboardSubscribe", DeleteDashboardSubscribeResponse.class);
    }

    /**
     *本接口用于删除数据加工任务
     * @param req DeleteDataTransformRequest
     * @return DeleteDataTransformResponse
     * @throws TencentCloudSDKException
     */
    public DeleteDataTransformResponse DeleteDataTransform(DeleteDataTransformRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteDataTransform", DeleteDataTransformResponse.class);
    }

    /**
     *删除DLC投递任务
     * @param req DeleteDlcDeliverRequest
     * @return DeleteDlcDeliverResponse
     * @throws TencentCloudSDKException
     */
    public DeleteDlcDeliverResponse DeleteDlcDeliver(DeleteDlcDeliverRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteDlcDeliver", DeleteDlcDeliverResponse.class);
    }

    /**
     *删除es导入配置
     * @param req DeleteEsRechargeRequest
     * @return DeleteEsRechargeResponse
     * @throws TencentCloudSDKException
     */
    public DeleteEsRechargeResponse DeleteEsRecharge(DeleteEsRechargeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteEsRecharge", DeleteEsRechargeResponse.class);
    }

    /**
     *本接口用于删除日志下载任务
     * @param req DeleteExportRequest
     * @return DeleteExportResponse
     * @throws TencentCloudSDKException
     */
    public DeleteExportResponse DeleteExport(DeleteExportRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteExport", DeleteExportResponse.class);
    }

    /**
     *删除主机指标采集配置
     * @param req DeleteHostMetricConfigRequest
     * @return DeleteHostMetricConfigResponse
     * @throws TencentCloudSDKException
     */
    public DeleteHostMetricConfigResponse DeleteHostMetricConfig(DeleteHostMetricConfigRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteHostMetricConfig", DeleteHostMetricConfigResponse.class);
    }

    /**
     *本接口用于删除日志主题的索引配置，删除索引配置后将无法检索和查询采集到的日志。
     * @param req DeleteIndexRequest
     * @return DeleteIndexResponse
     * @throws TencentCloudSDKException
     */
    public DeleteIndexResponse DeleteIndex(DeleteIndexRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteIndex", DeleteIndexResponse.class);
    }

    /**
     *本接口用于删除Kafka数据订阅任务
     * @param req DeleteKafkaRechargeRequest
     * @return DeleteKafkaRechargeResponse
     * @throws TencentCloudSDKException
     */
    public DeleteKafkaRechargeResponse DeleteKafkaRecharge(DeleteKafkaRechargeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteKafkaRecharge", DeleteKafkaRechargeResponse.class);
    }

    /**
     *修改日志信息
     * @param req DeleteLogRequest
     * @return DeleteLogResponse
     * @throws TencentCloudSDKException
     */
    public DeleteLogResponse DeleteLog(DeleteLogRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteLog", DeleteLogResponse.class);
    }

    /**
     *本接口用于删除日志集。
     * @param req DeleteLogsetRequest
     * @return DeleteLogsetResponse
     * @throws TencentCloudSDKException
     */
    public DeleteLogsetResponse DeleteLogset(DeleteLogsetRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteLogset", DeleteLogsetResponse.class);
    }

    /**
     *删除机器组
     * @param req DeleteMachineGroupRequest
     * @return DeleteMachineGroupResponse
     * @throws TencentCloudSDKException
     */
    public DeleteMachineGroupResponse DeleteMachineGroup(DeleteMachineGroupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteMachineGroup", DeleteMachineGroupResponse.class);
    }

    /**
     *用于删除机器组信息
     * @param req DeleteMachineGroupInfoRequest
     * @return DeleteMachineGroupInfoResponse
     * @throws TencentCloudSDKException
     */
    public DeleteMachineGroupInfoResponse DeleteMachineGroupInfo(DeleteMachineGroupInfoRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteMachineGroupInfo", DeleteMachineGroupInfoResponse.class);
    }

    /**
     *删除指标采集配置
     * @param req DeleteMetricConfigRequest
     * @return DeleteMetricConfigResponse
     * @throws TencentCloudSDKException
     */
    public DeleteMetricConfigResponse DeleteMetricConfig(DeleteMetricConfigRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteMetricConfig", DeleteMetricConfigResponse.class);
    }

    /**
     *删除指标订阅配置
     * @param req DeleteMetricSubscribeRequest
     * @return DeleteMetricSubscribeResponse
     * @throws TencentCloudSDKException
     */
    public DeleteMetricSubscribeResponse DeleteMetricSubscribe(DeleteMetricSubscribeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteMetricSubscribe", DeleteMetricSubscribeResponse.class);
    }

    /**
     *删除网络应用
     * @param req DeleteNetworkApplicationRequest
     * @return DeleteNetworkApplicationResponse
     * @throws TencentCloudSDKException
     */
    public DeleteNetworkApplicationResponse DeleteNetworkApplication(DeleteNetworkApplicationRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteNetworkApplication", DeleteNetworkApplicationResponse.class);
    }

    /**
     *该接口用于删除通知内容配置
     * @param req DeleteNoticeContentRequest
     * @return DeleteNoticeContentResponse
     * @throws TencentCloudSDKException
     */
    public DeleteNoticeContentResponse DeleteNoticeContent(DeleteNoticeContentRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteNoticeContent", DeleteNoticeContentResponse.class);
    }

    /**
     *本接口用于删除预聚合分析任务
     * @param req DeleteRecordingRuleTaskRequest
     * @return DeleteRecordingRuleTaskResponse
     * @throws TencentCloudSDKException
     */
    public DeleteRecordingRuleTaskResponse DeleteRecordingRuleTask(DeleteRecordingRuleTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteRecordingRuleTask", DeleteRecordingRuleTaskResponse.class);
    }

    /**
     *本接口用于删除yaml预聚合任务
     * @param req DeleteRecordingRuleYamlTaskRequest
     * @return DeleteRecordingRuleYamlTaskResponse
     * @throws TencentCloudSDKException
     */
    public DeleteRecordingRuleYamlTaskResponse DeleteRecordingRuleYamlTask(DeleteRecordingRuleYamlTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteRecordingRuleYamlTask", DeleteRecordingRuleYamlTaskResponse.class);
    }

    /**
     *删除RemoteWrite任务
     * @param req DeleteRemoteWriteTaskRequest
     * @return DeleteRemoteWriteTaskResponse
     * @throws TencentCloudSDKException
     */
    public DeleteRemoteWriteTaskResponse DeleteRemoteWriteTask(DeleteRemoteWriteTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteRemoteWriteTask", DeleteRemoteWriteTaskResponse.class);
    }

    /**
     *删除工作区。删除前需确认是否级联清理已接入的云产品（待产品确认）。
     * @param req DeleteResourceGraphRequest
     * @return DeleteResourceGraphResponse
     * @throws TencentCloudSDKException
     */
    public DeleteResourceGraphResponse DeleteResourceGraph(DeleteResourceGraphRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteResourceGraph", DeleteResourceGraphResponse.class);
    }

    /**
     *删除产品接入任务
     * @param req DeleteResourceGraphProductIngestTaskRequest
     * @return DeleteResourceGraphProductIngestTaskResponse
     * @throws TencentCloudSDKException
     */
    public DeleteResourceGraphProductIngestTaskResponse DeleteResourceGraphProductIngestTask(DeleteResourceGraphProductIngestTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteResourceGraphProductIngestTask", DeleteResourceGraphProductIngestTaskResponse.class);
    }

    /**
     *本接口用于删除aws导入任务
     * @param req DeleteS3RechargeRequest
     * @return DeleteS3RechargeResponse
     * @throws TencentCloudSDKException
     */
    public DeleteS3RechargeResponse DeleteS3Recharge(DeleteS3RechargeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteS3Recharge", DeleteS3RechargeResponse.class);
    }

    /**
     *本接口用于删除定时SQL分析任务
     * @param req DeleteScheduledSqlRequest
     * @return DeleteScheduledSqlResponse
     * @throws TencentCloudSDKException
     */
    public DeleteScheduledSqlResponse DeleteScheduledSql(DeleteScheduledSqlRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteScheduledSql", DeleteScheduledSqlResponse.class);
    }

    /**
     *删除查询视图
     * @param req DeleteSearchViewRequest
     * @return DeleteSearchViewResponse
     * @throws TencentCloudSDKException
     */
    public DeleteSearchViewResponse DeleteSearchView(DeleteSearchViewRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteSearchView", DeleteSearchViewResponse.class);
    }

    /**
     *删除投递COS任务
     * @param req DeleteShipperRequest
     * @return DeleteShipperResponse
     * @throws TencentCloudSDKException
     */
    public DeleteShipperResponse DeleteShipper(DeleteShipperRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteShipper", DeleteShipperResponse.class);
    }

    /**
     *删除Splunk投递任务
     * @param req DeleteSplunkDeliverRequest
     * @return DeleteSplunkDeliverResponse
     * @throws TencentCloudSDKException
     */
    public DeleteSplunkDeliverResponse DeleteSplunkDeliver(DeleteSplunkDeliverRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteSplunkDeliver", DeleteSplunkDeliverResponse.class);
    }

    /**
     *本接口用于删除日志或指标主题。
     * @param req DeleteTopicRequest
     * @return DeleteTopicResponse
     * @throws TencentCloudSDKException
     */
    public DeleteTopicResponse DeleteTopic(DeleteTopicRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteTopic", DeleteTopicResponse.class);
    }

    /**
     *该接口用于删除告警渠道回调配置。
     * @param req DeleteWebCallbackRequest
     * @return DeleteWebCallbackResponse
     * @throws TencentCloudSDKException
     */
    public DeleteWebCallbackResponse DeleteWebCallback(DeleteWebCallbackRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteWebCallback", DeleteWebCallbackResponse.class);
    }

    /**
     *获取Agent应用列表
     * @param req DescribeAgentApplicationsRequest
     * @return DescribeAgentApplicationsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAgentApplicationsResponse DescribeAgentApplications(DescribeAgentApplicationsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAgentApplications", DescribeAgentApplicationsResponse.class);
    }

    /**
     *获取agent对应的采集配置
     * @param req DescribeAgentConfigsRequest
     * @return DescribeAgentConfigsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAgentConfigsResponse DescribeAgentConfigs(DescribeAgentConfigsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAgentConfigs", DescribeAgentConfigsResponse.class);
    }

    /**
     *该接口用于获取通知渠道组列表
     * @param req DescribeAlarmNoticesRequest
     * @return DescribeAlarmNoticesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAlarmNoticesResponse DescribeAlarmNotices(DescribeAlarmNoticesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAlarmNotices", DescribeAlarmNoticesResponse.class);
    }

    /**
     *获取告警屏蔽配置规则
     * @param req DescribeAlarmShieldsRequest
     * @return DescribeAlarmShieldsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAlarmShieldsResponse DescribeAlarmShields(DescribeAlarmShieldsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAlarmShields", DescribeAlarmShieldsResponse.class);
    }

    /**
     *本接口用于获取告警策略列表。
     * @param req DescribeAlarmsRequest
     * @return DescribeAlarmsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAlarmsResponse DescribeAlarms(DescribeAlarmsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAlarms", DescribeAlarmsResponse.class);
    }

    /**
     *获取告警历史，例如今天未恢复的告警
     * @param req DescribeAlertRecordHistoryRequest
     * @return DescribeAlertRecordHistoryResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAlertRecordHistoryResponse DescribeAlertRecordHistory(DescribeAlertRecordHistoryRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAlertRecordHistory", DescribeAlertRecordHistoryResponse.class);
    }

    /**
     *本接口用于查询API Key信息
     * @param req DescribeApiKeyRequest
     * @return DescribeApiKeyResponse
     * @throws TencentCloudSDKException
     */
    public DescribeApiKeyResponse DescribeApiKey(DescribeApiKeyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeApiKey", DescribeApiKeyResponse.class);
    }

    /**
     *本接口用于查询API Key信息列表
     * @param req DescribeApiKeysRequest
     * @return DescribeApiKeysResponse
     * @throws TencentCloudSDKException
     */
    public DescribeApiKeysResponse DescribeApiKeys(DescribeApiKeysRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeApiKeys", DescribeApiKeysResponse.class);
    }

    /**
     *获取CLS投递任务列表
     * @param req DescribeCLSDeliverTasksRequest
     * @return DescribeCLSDeliverTasksResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCLSDeliverTasksResponse DescribeCLSDeliverTasks(DescribeCLSDeliverTasksRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCLSDeliverTasks", DescribeCLSDeliverTasksResponse.class);
    }

    /**
     *云产品接入使用相关接口
     * @param req DescribeCloudProductLogTasksRequest
     * @return DescribeCloudProductLogTasksResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudProductLogTasksResponse DescribeCloudProductLogTasks(DescribeCloudProductLogTasksRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudProductLogTasks", DescribeCloudProductLogTasksResponse.class);
    }

    /**
     *获取指标订阅配置
     * @param req DescribeClusterBaseMetricConfigsRequest
     * @return DescribeClusterBaseMetricConfigsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeClusterBaseMetricConfigsResponse DescribeClusterBaseMetricConfigs(DescribeClusterBaseMetricConfigsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeClusterBaseMetricConfigs", DescribeClusterBaseMetricConfigsResponse.class);
    }

    /**
     *获取指标订阅配置
     * @param req DescribeClusterMetricConfigsRequest
     * @return DescribeClusterMetricConfigsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeClusterMetricConfigsResponse DescribeClusterMetricConfigs(DescribeClusterMetricConfigsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeClusterMetricConfigs", DescribeClusterMetricConfigsResponse.class);
    }

    /**
     *本接口用于获取特殊采集配置，特殊采集配置应用于自建K8S环境的采集Agent
     * @param req DescribeConfigExtrasRequest
     * @return DescribeConfigExtrasResponse
     * @throws TencentCloudSDKException
     */
    public DescribeConfigExtrasResponse DescribeConfigExtras(DescribeConfigExtrasRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeConfigExtras", DescribeConfigExtrasResponse.class);
    }

    /**
     *获取采集规则配置所绑定的机器组
     * @param req DescribeConfigMachineGroupsRequest
     * @return DescribeConfigMachineGroupsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeConfigMachineGroupsResponse DescribeConfigMachineGroups(DescribeConfigMachineGroupsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeConfigMachineGroups", DescribeConfigMachineGroupsResponse.class);
    }

    /**
     *获取采集规则配置
     * @param req DescribeConfigsRequest
     * @return DescribeConfigsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeConfigsResponse DescribeConfigs(DescribeConfigsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeConfigs", DescribeConfigsResponse.class);
    }

    /**
     *批量查询控制台分享列表
     * @param req DescribeConsoleSharingListRequest
     * @return DescribeConsoleSharingListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeConsoleSharingListResponse DescribeConsoleSharingList(DescribeConsoleSharingListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeConsoleSharingList", DescribeConsoleSharingListResponse.class);
    }

    /**
     *查询DataSight控制台实例列表
     * @param req DescribeConsolesRequest
     * @return DescribeConsolesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeConsolesResponse DescribeConsoles(DescribeConsolesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeConsoles", DescribeConsolesResponse.class);
    }

    /**
     *本接口用于获取投递配置
     * @param req DescribeConsumerRequest
     * @return DescribeConsumerResponse
     * @throws TencentCloudSDKException
     */
    public DescribeConsumerResponse DescribeConsumer(DescribeConsumerRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeConsumer", DescribeConsumerResponse.class);
    }

    /**
     *获取消费组列表
     * @param req DescribeConsumerGroupsRequest
     * @return DescribeConsumerGroupsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeConsumerGroupsResponse DescribeConsumerGroups(DescribeConsumerGroupsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeConsumerGroups", DescribeConsumerGroupsResponse.class);
    }

    /**
     *获取消费组点位信息
     * @param req DescribeConsumerOffsetsRequest
     * @return DescribeConsumerOffsetsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeConsumerOffsetsResponse DescribeConsumerOffsets(DescribeConsumerOffsetsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeConsumerOffsets", DescribeConsumerOffsetsResponse.class);
    }

    /**
     *本接口用于kafka投递数据预览
     * @param req DescribeConsumerPreviewRequest
     * @return DescribeConsumerPreviewResponse
     * @throws TencentCloudSDKException
     */
    public DescribeConsumerPreviewResponse DescribeConsumerPreview(DescribeConsumerPreviewRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeConsumerPreview", DescribeConsumerPreviewResponse.class);
    }

    /**
     *获取投递规则信息列表
     * @param req DescribeConsumersRequest
     * @return DescribeConsumersResponse
     * @throws TencentCloudSDKException
     */
    public DescribeConsumersResponse DescribeConsumers(DescribeConsumersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeConsumers", DescribeConsumersResponse.class);
    }

    /**
     *本接口用于获取cos导入配置
     * @param req DescribeCosRechargesRequest
     * @return DescribeCosRechargesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCosRechargesResponse DescribeCosRecharges(DescribeCosRechargesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCosRecharges", DescribeCosRechargesResponse.class);
    }

    /**
     *本接口用于获取仪表盘订阅列表，支持分页
     * @param req DescribeDashboardSubscribesRequest
     * @return DescribeDashboardSubscribesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeDashboardSubscribesResponse DescribeDashboardSubscribes(DescribeDashboardSubscribesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeDashboardSubscribes", DescribeDashboardSubscribesResponse.class);
    }

    /**
     *本接口用于获取仪表盘
     * @param req DescribeDashboardsRequest
     * @return DescribeDashboardsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeDashboardsResponse DescribeDashboards(DescribeDashboardsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeDashboards", DescribeDashboardsResponse.class);
    }

    /**
     *本接口用于获取数据加工任务列表基本信息
     * @param req DescribeDataTransformInfoRequest
     * @return DescribeDataTransformInfoResponse
     * @throws TencentCloudSDKException
     */
    public DescribeDataTransformInfoResponse DescribeDataTransformInfo(DescribeDataTransformInfoRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeDataTransformInfo", DescribeDataTransformInfoResponse.class);
    }

    /**
     *获取告警渠道回调配置列表。
     * @param req DescribeDlcDeliversRequest
     * @return DescribeDlcDeliversResponse
     * @throws TencentCloudSDKException
     */
    public DescribeDlcDeliversResponse DescribeDlcDelivers(DescribeDlcDeliversRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeDlcDelivers", DescribeDlcDeliversResponse.class);
    }

    /**
     *es导入预览
     * @param req DescribeEsRechargePreviewRequest
     * @return DescribeEsRechargePreviewResponse
     * @throws TencentCloudSDKException
     */
    public DescribeEsRechargePreviewResponse DescribeEsRechargePreview(DescribeEsRechargePreviewRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeEsRechargePreview", DescribeEsRechargePreviewResponse.class);
    }

    /**
     *获取es导入配置
     * @param req DescribeEsRechargesRequest
     * @return DescribeEsRechargesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeEsRechargesResponse DescribeEsRecharges(DescribeEsRechargesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeEsRecharges", DescribeEsRechargesResponse.class);
    }

    /**
     *本接口用于获取日志下载任务列表
     * @param req DescribeExportsRequest
     * @return DescribeExportsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeExportsResponse DescribeExports(DescribeExportsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeExports", DescribeExportsResponse.class);
    }

    /**
     *获取指标订阅配置
     * @param req DescribeHostMetricConfigsRequest
     * @return DescribeHostMetricConfigsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeHostMetricConfigsResponse DescribeHostMetricConfigs(DescribeHostMetricConfigsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeHostMetricConfigs", DescribeHostMetricConfigsResponse.class);
    }

    /**
     *本接口用于获取索引配置信息
     * @param req DescribeIndexRequest
     * @return DescribeIndexResponse
     * @throws TencentCloudSDKException
     */
    public DescribeIndexResponse DescribeIndex(DescribeIndexRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeIndex", DescribeIndexResponse.class);
    }

    /**
     *获取Kafka协议消费信息
     * @param req DescribeKafkaConsumerRequest
     * @return DescribeKafkaConsumerResponse
     * @throws TencentCloudSDKException
     */
    public DescribeKafkaConsumerResponse DescribeKafkaConsumer(DescribeKafkaConsumerRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeKafkaConsumer", DescribeKafkaConsumerResponse.class);
    }

    /**
     *获取Kafka协议消费组详情
     * @param req DescribeKafkaConsumerGroupDetailRequest
     * @return DescribeKafkaConsumerGroupDetailResponse
     * @throws TencentCloudSDKException
     */
    public DescribeKafkaConsumerGroupDetailResponse DescribeKafkaConsumerGroupDetail(DescribeKafkaConsumerGroupDetailRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeKafkaConsumerGroupDetail", DescribeKafkaConsumerGroupDetailResponse.class);
    }

    /**
     *获取Kafka协议消费组信息列表
     * @param req DescribeKafkaConsumerGroupListRequest
     * @return DescribeKafkaConsumerGroupListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeKafkaConsumerGroupListResponse DescribeKafkaConsumerGroupList(DescribeKafkaConsumerGroupListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeKafkaConsumerGroupList", DescribeKafkaConsumerGroupListResponse.class);
    }

    /**
     *kafka协议消费预览接口
     * @param req DescribeKafkaConsumerPreviewRequest
     * @return DescribeKafkaConsumerPreviewResponse
     * @throws TencentCloudSDKException
     */
    public DescribeKafkaConsumerPreviewResponse DescribeKafkaConsumerPreview(DescribeKafkaConsumerPreviewRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeKafkaConsumerPreview", DescribeKafkaConsumerPreviewResponse.class);
    }

    /**
     *本接口用于获取kafka协议消费主题信息列表
     * @param req DescribeKafkaConsumerTopicsRequest
     * @return DescribeKafkaConsumerTopicsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeKafkaConsumerTopicsResponse DescribeKafkaConsumerTopics(DescribeKafkaConsumerTopicsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeKafkaConsumerTopics", DescribeKafkaConsumerTopicsResponse.class);
    }

    /**
     *本接口用于获取Kafka数据订阅任务
     * @param req DescribeKafkaRechargesRequest
     * @return DescribeKafkaRechargesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeKafkaRechargesResponse DescribeKafkaRecharges(DescribeKafkaRechargesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeKafkaRecharges", DescribeKafkaRechargesResponse.class);
    }

    /**
     *本接口用于搜索日志上下文附近的内容，部分日志采集方式不支持本接口，详情参考[上下文检索](https://cloud.tencent.com/document/product/614/53248)。
**注意事项**：
1. API返回数据包最大49MB，返回数据量大时，建议启用 gzip 压缩（HTTP Request Header Accept-Encoding:gzip）。
2. 本接口存在频率限制，不适合批量读取海量日志，如需下载或实时读取日志，建议使用[日志下载](https://cloud.tencent.com/document/product/614/52901)或[投递与消费](https://cloud.tencent.com/document/product/614/37908)功能。
     * @param req DescribeLogContextRequest
     * @return DescribeLogContextResponse
     * @throws TencentCloudSDKException
     */
    public DescribeLogContextResponse DescribeLogContext(DescribeLogContextRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeLogContext", DescribeLogContextResponse.class);
    }

    /**
     *本接口用于构建日志数量直方图
     * @param req DescribeLogHistogramRequest
     * @return DescribeLogHistogramResponse
     * @throws TencentCloudSDKException
     */
    public DescribeLogHistogramResponse DescribeLogHistogram(DescribeLogHistogramRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeLogHistogram", DescribeLogHistogramResponse.class);
    }

    /**
     *本接口用于获取日志集信息列表。
     * @param req DescribeLogsetsRequest
     * @return DescribeLogsetsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeLogsetsResponse DescribeLogsets(DescribeLogsetsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeLogsets", DescribeLogsetsResponse.class);
    }

    /**
     *获取机器组绑定的采集规则配置
     * @param req DescribeMachineGroupConfigsRequest
     * @return DescribeMachineGroupConfigsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeMachineGroupConfigsResponse DescribeMachineGroupConfigs(DescribeMachineGroupConfigsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeMachineGroupConfigs", DescribeMachineGroupConfigsResponse.class);
    }

    /**
     *获取机器组信息列表
     * @param req DescribeMachineGroupsRequest
     * @return DescribeMachineGroupsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeMachineGroupsResponse DescribeMachineGroups(DescribeMachineGroupsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeMachineGroups", DescribeMachineGroupsResponse.class);
    }

    /**
     *获取指定机器组下的机器状态
     * @param req DescribeMachinesRequest
     * @return DescribeMachinesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeMachinesResponse DescribeMachines(DescribeMachinesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeMachines", DescribeMachinesResponse.class);
    }

    /**
     *获取指标订阅配置
     * @param req DescribeMetricCorrectDimensionRequest
     * @return DescribeMetricCorrectDimensionResponse
     * @throws TencentCloudSDKException
     */
    public DescribeMetricCorrectDimensionResponse DescribeMetricCorrectDimension(DescribeMetricCorrectDimensionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeMetricCorrectDimension", DescribeMetricCorrectDimensionResponse.class);
    }

    /**
     *创建指标订阅配置
     * @param req DescribeMetricSubscribePreviewRequest
     * @return DescribeMetricSubscribePreviewResponse
     * @throws TencentCloudSDKException
     */
    public DescribeMetricSubscribePreviewResponse DescribeMetricSubscribePreview(DescribeMetricSubscribePreviewRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeMetricSubscribePreview", DescribeMetricSubscribePreviewResponse.class);
    }

    /**
     *获取指标订阅配置
     * @param req DescribeMetricSubscribesRequest
     * @return DescribeMetricSubscribesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeMetricSubscribesResponse DescribeMetricSubscribes(DescribeMetricSubscribesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeMetricSubscribes", DescribeMetricSubscribesResponse.class);
    }

    /**
     *获取网络应用详情
     * @param req DescribeNetworkApplicationDetailRequest
     * @return DescribeNetworkApplicationDetailResponse
     * @throws TencentCloudSDKException
     */
    public DescribeNetworkApplicationDetailResponse DescribeNetworkApplicationDetail(DescribeNetworkApplicationDetailRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeNetworkApplicationDetail", DescribeNetworkApplicationDetailResponse.class);
    }

    /**
     *获取网络应用列表
     * @param req DescribeNetworkApplicationsRequest
     * @return DescribeNetworkApplicationsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeNetworkApplicationsResponse DescribeNetworkApplications(DescribeNetworkApplicationsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeNetworkApplications", DescribeNetworkApplicationsResponse.class);
    }

    /**
     *获取通知内容列表
     * @param req DescribeNoticeContentsRequest
     * @return DescribeNoticeContentsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeNoticeContentsResponse DescribeNoticeContents(DescribeNoticeContentsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeNoticeContents", DescribeNoticeContentsResponse.class);
    }

    /**
     *该接口已废弃，如需获取分区数量，请使用DescribeTopics接口。
     * @param req DescribePartitionsRequest
     * @return DescribePartitionsResponse
     * @throws TencentCloudSDKException
     */
    public DescribePartitionsResponse DescribePartitions(DescribePartitionsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribePartitions", DescribePartitionsResponse.class);
    }

    /**
     *获取重建索引任务列表
     * @param req DescribeRebuildIndexTasksRequest
     * @return DescribeRebuildIndexTasksResponse
     * @throws TencentCloudSDKException
     */
    public DescribeRebuildIndexTasksResponse DescribeRebuildIndexTasks(DescribeRebuildIndexTasksRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeRebuildIndexTasks", DescribeRebuildIndexTasksResponse.class);
    }

    /**
     *本接口用于获取预聚合任务列表
     * @param req DescribeRecordingRuleTaskRequest
     * @return DescribeRecordingRuleTaskResponse
     * @throws TencentCloudSDKException
     */
    public DescribeRecordingRuleTaskResponse DescribeRecordingRuleTask(DescribeRecordingRuleTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeRecordingRuleTask", DescribeRecordingRuleTaskResponse.class);
    }

    /**
     *本接口用于获取yaml预聚合任务列表
     * @param req DescribeRecordingRuleYamlTaskRequest
     * @return DescribeRecordingRuleYamlTaskResponse
     * @throws TencentCloudSDKException
     */
    public DescribeRecordingRuleYamlTaskResponse DescribeRecordingRuleYamlTask(DescribeRecordingRuleYamlTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeRecordingRuleYamlTask", DescribeRecordingRuleYamlTaskResponse.class);
    }

    /**
     *本接口获取RemoteWrite投递任务列表
     * @param req DescribeRemoteWriteTasksRequest
     * @return DescribeRemoteWriteTasksResponse
     * @throws TencentCloudSDKException
     */
    public DescribeRemoteWriteTasksResponse DescribeRemoteWriteTasks(DescribeRemoteWriteTasksRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeRemoteWriteTasks", DescribeRemoteWriteTasksResponse.class);
    }

    /**
     *查询单个云产品接入的详情，包含基本信息、实例选择、eBPF 采集规则和关联的日志主题。
     * @param req DescribeResourceGraphDetailRequest
     * @return DescribeResourceGraphDetailResponse
     * @throws TencentCloudSDKException
     */
    public DescribeResourceGraphDetailResponse DescribeResourceGraphDetail(DescribeResourceGraphDetailRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeResourceGraphDetail", DescribeResourceGraphDetailResponse.class);
    }

    /**
     *分页查询资源图谱实体列表。Filters 支持  Product / EntityClassName / Keyword 过滤；TagFilter 由于结构特殊（key 单选 + values 多选）独立成字段。
     * @param req DescribeResourceGraphEntitiesRequest
     * @return DescribeResourceGraphEntitiesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeResourceGraphEntitiesResponse DescribeResourceGraphEntities(DescribeResourceGraphEntitiesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeResourceGraphEntities", DescribeResourceGraphEntitiesResponse.class);
    }

    /**
     *以指定实体为中心，按 Direction（上/下游/全部）+ Hop（跳数）查询依赖拓扑，同时返回拓扑图（节点+边）、4 张卡片汇总、列表区数据、产品 tag 汇总。
     * @param req DescribeResourceGraphEntityDependencyRequest
     * @return DescribeResourceGraphEntityDependencyResponse
     * @throws TencentCloudSDKException
     */
    public DescribeResourceGraphEntityDependencyResponse DescribeResourceGraphEntityDependency(DescribeResourceGraphEntityDependencyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeResourceGraphEntityDependency", DescribeResourceGraphEntityDependencyResponse.class);
    }

    /**
     *查询单个实体的完整详情，包含基本信息、动态属性、标签、关联主题。
     * @param req DescribeResourceGraphEntityDetailRequest
     * @return DescribeResourceGraphEntityDetailResponse
     * @throws TencentCloudSDKException
     */
    public DescribeResourceGraphEntityDetailResponse DescribeResourceGraphEntityDetail(DescribeResourceGraphEntityDetailRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeResourceGraphEntityDetail", DescribeResourceGraphEntityDetailResponse.class);
    }

    /**
     *查询资源图谱失败详情
     * @param req DescribeResourceGraphFailureDetailRequest
     * @return DescribeResourceGraphFailureDetailResponse
     * @throws TencentCloudSDKException
     */
    public DescribeResourceGraphFailureDetailResponse DescribeResourceGraphFailureDetail(DescribeResourceGraphFailureDetailRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeResourceGraphFailureDetail", DescribeResourceGraphFailureDetailResponse.class);
    }

    /**
     *查询资源图谱失败详情
     * @param req DescribeResourceGraphIngestTaskFailureDetailRequest
     * @return DescribeResourceGraphIngestTaskFailureDetailResponse
     * @throws TencentCloudSDKException
     */
    public DescribeResourceGraphIngestTaskFailureDetailResponse DescribeResourceGraphIngestTaskFailureDetail(DescribeResourceGraphIngestTaskFailureDetailRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeResourceGraphIngestTaskFailureDetail", DescribeResourceGraphIngestTaskFailureDetailResponse.class);
    }

    /**
     *查询单个云产品接入的详情，包含基本信息、实例选择、eBPF 采集规则和关联的日志主题。
     * @param req DescribeResourceGraphProductIngestTaskDetailRequest
     * @return DescribeResourceGraphProductIngestTaskDetailResponse
     * @throws TencentCloudSDKException
     */
    public DescribeResourceGraphProductIngestTaskDetailResponse DescribeResourceGraphProductIngestTaskDetail(DescribeResourceGraphProductIngestTaskDetailRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeResourceGraphProductIngestTaskDetail", DescribeResourceGraphProductIngestTaskDetailResponse.class);
    }

    /**
     *分页查询云产品接入列表，返回顶部 4 张卡片汇总 + 列表行。支持按 Status / CollectMethod / Product / Name 过滤。
     * @param req DescribeResourceGraphProductIngestTaskListRequest
     * @return DescribeResourceGraphProductIngestTaskListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeResourceGraphProductIngestTaskListResponse DescribeResourceGraphProductIngestTaskList(DescribeResourceGraphProductIngestTaskListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeResourceGraphProductIngestTaskList", DescribeResourceGraphProductIngestTaskListResponse.class);
    }

    /**
     *资源图谱tke集群接入状态
     * @param req DescribeResourceGraphTkeClusterStatusRequest
     * @return DescribeResourceGraphTkeClusterStatusResponse
     * @throws TencentCloudSDKException
     */
    public DescribeResourceGraphTkeClusterStatusResponse DescribeResourceGraphTkeClusterStatus(DescribeResourceGraphTkeClusterStatusRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeResourceGraphTkeClusterStatus", DescribeResourceGraphTkeClusterStatusResponse.class);
    }

    /**
     *分页查询工作区列表，支持按 WorkAreaId / Name / Region 过滤。
     * @param req DescribeResourceGraphsRequest
     * @return DescribeResourceGraphsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeResourceGraphsResponse DescribeResourceGraphs(DescribeResourceGraphsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeResourceGraphs", DescribeResourceGraphsResponse.class);
    }

    /**
     *本接口用于获取cos导入配置
     * @param req DescribeS3RechargesRequest
     * @return DescribeS3RechargesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeS3RechargesResponse DescribeS3Recharges(DescribeS3RechargesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeS3Recharges", DescribeS3RechargesResponse.class);
    }

    /**
     *本接口用于获取定时SQL分析任务列表
     * @param req DescribeScheduledSqlInfoRequest
     * @return DescribeScheduledSqlInfoResponse
     * @throws TencentCloudSDKException
     */
    public DescribeScheduledSqlInfoResponse DescribeScheduledSqlInfo(DescribeScheduledSqlInfoRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeScheduledSqlInfo", DescribeScheduledSqlInfoResponse.class);
    }

    /**
     *获取查询视图列表
     * @param req DescribeSearchViewsRequest
     * @return DescribeSearchViewsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeSearchViewsResponse DescribeSearchViews(DescribeSearchViewsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeSearchViews", DescribeSearchViewsResponse.class);
    }

    /**
     *获取投递任务列表
     * @param req DescribeShipperTasksRequest
     * @return DescribeShipperTasksResponse
     * @throws TencentCloudSDKException
     */
    public DescribeShipperTasksResponse DescribeShipperTasks(DescribeShipperTasksRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeShipperTasks", DescribeShipperTasksResponse.class);
    }

    /**
     *获取投递到COS的任务配置信息
     * @param req DescribeShippersRequest
     * @return DescribeShippersResponse
     * @throws TencentCloudSDKException
     */
    public DescribeShippersResponse DescribeShippers(DescribeShippersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeShippers", DescribeShippersResponse.class);
    }

    /**
     *获取Splunk投递任务列表
     * @param req DescribeSplunkDeliversRequest
     * @return DescribeSplunkDeliversResponse
     * @throws TencentCloudSDKException
     */
    public DescribeSplunkDeliversResponse DescribeSplunkDelivers(DescribeSplunkDeliversRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeSplunkDelivers", DescribeSplunkDeliversResponse.class);
    }

    /**
     *splunk投递任务预览
     * @param req DescribeSplunkPreviewRequest
     * @return DescribeSplunkPreviewResponse
     * @throws TencentCloudSDKException
     */
    public DescribeSplunkPreviewResponse DescribeSplunkPreview(DescribeSplunkPreviewRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeSplunkPreview", DescribeSplunkPreviewResponse.class);
    }

    /**
     *获取指标订阅配置
     * @param req DescribeTopicBaseMetricConfigsRequest
     * @return DescribeTopicBaseMetricConfigsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeTopicBaseMetricConfigsResponse DescribeTopicBaseMetricConfigs(DescribeTopicBaseMetricConfigsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeTopicBaseMetricConfigs", DescribeTopicBaseMetricConfigsResponse.class);
    }

    /**
     *获取指标订阅配置
     * @param req DescribeTopicMetricConfigsRequest
     * @return DescribeTopicMetricConfigsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeTopicMetricConfigsResponse DescribeTopicMetricConfigs(DescribeTopicMetricConfigsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeTopicMetricConfigs", DescribeTopicMetricConfigsResponse.class);
    }

    /**
     *本接口用于获取日志或指标主题列表，支持分页
     * @param req DescribeTopicsRequest
     * @return DescribeTopicsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeTopicsResponse DescribeTopics(DescribeTopicsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeTopics", DescribeTopicsResponse.class);
    }

    /**
     *获取告警渠道回调配置列表。
     * @param req DescribeWebCallbacksRequest
     * @return DescribeWebCallbacksResponse
     * @throws TencentCloudSDKException
     */
    public DescribeWebCallbacksResponse DescribeWebCallbacks(DescribeWebCallbacksRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeWebCallbacks", DescribeWebCallbacksResponse.class);
    }

    /**
     *预估重建索引任务
     * @param req EstimateRebuildIndexTaskRequest
     * @return EstimateRebuildIndexTaskResponse
     * @throws TencentCloudSDKException
     */
    public EstimateRebuildIndexTaskResponse EstimateRebuildIndexTask(EstimateRebuildIndexTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "EstimateRebuildIndexTask", EstimateRebuildIndexTaskResponse.class);
    }

    /**
     *本接口用于获取告警策略执行详情
     * @param req GetAlarmLogRequest
     * @return GetAlarmLogResponse
     * @throws TencentCloudSDKException
     */
    public GetAlarmLogResponse GetAlarmLog(GetAlarmLogRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetAlarmLog", GetAlarmLogResponse.class);
    }

    /**
     *查询日志服务是否开通
API 中 Region 填写任意一个地域均可，建议使用广州(ap-guangzhou)
     * @param req GetClsServiceRequest
     * @return GetClsServiceResponse
     * @throws TencentCloudSDKException
     */
    public GetClsServiceResponse GetClsService(GetClsServiceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetClsService", GetClsServiceResponse.class);
    }

    /**
     *获取时序label values列表
     * @param req GetMetricLabelValuesRequest
     * @return GetMetricLabelValuesResponse
     * @throws TencentCloudSDKException
     */
    public GetMetricLabelValuesResponse GetMetricLabelValues(GetMetricLabelValuesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetMetricLabelValues", GetMetricLabelValuesResponse.class);
    }

    /**
     *该接口已废弃，如需修改分区数量，请使用ModifyTopic接口。
     * @param req MergePartitionRequest
     * @return MergePartitionResponse
     * @throws TencentCloudSDKException
     */
    public MergePartitionResponse MergePartition(MergePartitionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "MergePartition", MergePartitionResponse.class);
    }

    /**
     *本接口用于修改Agent应用
     * @param req ModifyAgentApplicationRequest
     * @return ModifyAgentApplicationResponse
     * @throws TencentCloudSDKException
     */
    public ModifyAgentApplicationResponse ModifyAgentApplication(ModifyAgentApplicationRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyAgentApplication", ModifyAgentApplicationResponse.class);
    }

    /**
     *本接口用于修改告警策略。需要至少修改一项有效内容。
     * @param req ModifyAlarmRequest
     * @return ModifyAlarmResponse
     * @throws TencentCloudSDKException
     */
    public ModifyAlarmResponse ModifyAlarm(ModifyAlarmRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyAlarm", ModifyAlarmResponse.class);
    }

    /**
     *该接口用于修改通知渠道组
     * @param req ModifyAlarmNoticeRequest
     * @return ModifyAlarmNoticeResponse
     * @throws TencentCloudSDKException
     */
    public ModifyAlarmNoticeResponse ModifyAlarmNotice(ModifyAlarmNoticeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyAlarmNotice", ModifyAlarmNoticeResponse.class);
    }

    /**
     *该接口用于修改告警屏蔽规则。当告警屏蔽规则为失效中时，无法对其进行修改
     * @param req ModifyAlarmShieldRequest
     * @return ModifyAlarmShieldResponse
     * @throws TencentCloudSDKException
     */
    public ModifyAlarmShieldResponse ModifyAlarmShield(ModifyAlarmShieldRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyAlarmShield", ModifyAlarmShieldResponse.class);
    }

    /**
     *本接口用于修改API Key状态
     * @param req ModifyApiKeyStatusRequest
     * @return ModifyApiKeyStatusResponse
     * @throws TencentCloudSDKException
     */
    public ModifyApiKeyStatusResponse ModifyApiKeyStatus(ModifyApiKeyStatusRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyApiKeyStatus", ModifyApiKeyStatusResponse.class);
    }

    /**
     *修改CLS投递任务
     * @param req ModifyCLSDeliverTaskRequest
     * @return ModifyCLSDeliverTaskResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCLSDeliverTaskResponse ModifyCLSDeliverTask(ModifyCLSDeliverTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCLSDeliverTask", ModifyCLSDeliverTaskResponse.class);
    }

    /**
     *内部云产品接入使用相关接口
     * @param req ModifyCloudProductLogCollectionRequest
     * @return ModifyCloudProductLogCollectionResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCloudProductLogCollectionResponse ModifyCloudProductLogCollection(ModifyCloudProductLogCollectionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCloudProductLogCollection", ModifyCloudProductLogCollectionResponse.class);
    }

    /**
     *修改采集规则配置
     * @param req ModifyConfigRequest
     * @return ModifyConfigResponse
     * @throws TencentCloudSDKException
     */
    public ModifyConfigResponse ModifyConfig(ModifyConfigRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyConfig", ModifyConfigResponse.class);
    }

    /**
     *本接口用于修改特殊采集配置任务，特殊采集配置应用于自建K8S环境的采集Agent
     * @param req ModifyConfigExtraRequest
     * @return ModifyConfigExtraResponse
     * @throws TencentCloudSDKException
     */
    public ModifyConfigExtraResponse ModifyConfigExtra(ModifyConfigExtraRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyConfigExtra", ModifyConfigExtraResponse.class);
    }

    /**
     *本接口用于编辑DataSight控制台
     * @param req ModifyConsoleRequest
     * @return ModifyConsoleResponse
     * @throws TencentCloudSDKException
     */
    public ModifyConsoleResponse ModifyConsole(ModifyConsoleRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyConsole", ModifyConsoleResponse.class);
    }

    /**
     *修改控制台分享，目前仅允许修改有效期
     * @param req ModifyConsoleSharingRequest
     * @return ModifyConsoleSharingResponse
     * @throws TencentCloudSDKException
     */
    public ModifyConsoleSharingResponse ModifyConsoleSharing(ModifyConsoleSharingRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyConsoleSharing", ModifyConsoleSharingResponse.class);
    }

    /**
     *本接口用于修改投递Ckafka任务
     * @param req ModifyConsumerRequest
     * @return ModifyConsumerResponse
     * @throws TencentCloudSDKException
     */
    public ModifyConsumerResponse ModifyConsumer(ModifyConsumerRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyConsumer", ModifyConsumerResponse.class);
    }

    /**
     *更新消费组信息
     * @param req ModifyConsumerGroupRequest
     * @return ModifyConsumerGroupResponse
     * @throws TencentCloudSDKException
     */
    public ModifyConsumerGroupResponse ModifyConsumerGroup(ModifyConsumerGroupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyConsumerGroup", ModifyConsumerGroupResponse.class);
    }

    /**
     *本接口用于修改cos导入任务
     * @param req ModifyCosRechargeRequest
     * @return ModifyCosRechargeResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCosRechargeResponse ModifyCosRecharge(ModifyCosRechargeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCosRecharge", ModifyCosRechargeResponse.class);
    }

    /**
     *本接口用于修改仪表盘
     * @param req ModifyDashboardRequest
     * @return ModifyDashboardResponse
     * @throws TencentCloudSDKException
     */
    public ModifyDashboardResponse ModifyDashboard(ModifyDashboardRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyDashboard", ModifyDashboardResponse.class);
    }

    /**
     *此接口用于修改仪表盘订阅
     * @param req ModifyDashboardSubscribeRequest
     * @return ModifyDashboardSubscribeResponse
     * @throws TencentCloudSDKException
     */
    public ModifyDashboardSubscribeResponse ModifyDashboardSubscribe(ModifyDashboardSubscribeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyDashboardSubscribe", ModifyDashboardSubscribeResponse.class);
    }

    /**
     *本接口用于修改数据加工任务
     * @param req ModifyDataTransformRequest
     * @return ModifyDataTransformResponse
     * @throws TencentCloudSDKException
     */
    public ModifyDataTransformResponse ModifyDataTransform(ModifyDataTransformRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyDataTransform", ModifyDataTransformResponse.class);
    }

    /**
     *修改DLC投递任务
     * @param req ModifyDlcDeliverRequest
     * @return ModifyDlcDeliverResponse
     * @throws TencentCloudSDKException
     */
    public ModifyDlcDeliverResponse ModifyDlcDeliver(ModifyDlcDeliverRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyDlcDeliver", ModifyDlcDeliverResponse.class);
    }

    /**
     *修改es导入配置
     * @param req ModifyEsRechargeRequest
     * @return ModifyEsRechargeResponse
     * @throws TencentCloudSDKException
     */
    public ModifyEsRechargeResponse ModifyEsRecharge(ModifyEsRechargeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyEsRecharge", ModifyEsRechargeResponse.class);
    }

    /**
     *修改主机指标采集配置
     * @param req ModifyHostMetricConfigRequest
     * @return ModifyHostMetricConfigResponse
     * @throws TencentCloudSDKException
     */
    public ModifyHostMetricConfigResponse ModifyHostMetricConfig(ModifyHostMetricConfigRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyHostMetricConfig", ModifyHostMetricConfigResponse.class);
    }

    /**
     *本接口用于修改索引配置，该接口除受默认接口请求频率限制外，针对单个日志主题，并发数不能超过1，即同一时间同一个日志主题只能有一个正在执行的索引配置修改操作。
     * @param req ModifyIndexRequest
     * @return ModifyIndexResponse
     * @throws TencentCloudSDKException
     */
    public ModifyIndexResponse ModifyIndex(ModifyIndexRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyIndex", ModifyIndexResponse.class);
    }

    /**
     *修改Kafka协议消费信息
     * @param req ModifyKafkaConsumerRequest
     * @return ModifyKafkaConsumerResponse
     * @throws TencentCloudSDKException
     */
    public ModifyKafkaConsumerResponse ModifyKafkaConsumer(ModifyKafkaConsumerRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyKafkaConsumer", ModifyKafkaConsumerResponse.class);
    }

    /**
     *修改Kafka协议消费组点位
     * @param req ModifyKafkaConsumerGroupOffsetRequest
     * @return ModifyKafkaConsumerGroupOffsetResponse
     * @throws TencentCloudSDKException
     */
    public ModifyKafkaConsumerGroupOffsetResponse ModifyKafkaConsumerGroupOffset(ModifyKafkaConsumerGroupOffsetRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyKafkaConsumerGroupOffset", ModifyKafkaConsumerGroupOffsetResponse.class);
    }

    /**
     *本接口用于修改Kafka数据订阅任务
     * @param req ModifyKafkaRechargeRequest
     * @return ModifyKafkaRechargeResponse
     * @throws TencentCloudSDKException
     */
    public ModifyKafkaRechargeResponse ModifyKafkaRecharge(ModifyKafkaRechargeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyKafkaRecharge", ModifyKafkaRechargeResponse.class);
    }

    /**
     *修改日志信息
     * @param req ModifyLogRequest
     * @return ModifyLogResponse
     * @throws TencentCloudSDKException
     */
    public ModifyLogResponse ModifyLog(ModifyLogRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyLog", ModifyLogResponse.class);
    }

    /**
     *本接口用于修改日志集信息
     * @param req ModifyLogsetRequest
     * @return ModifyLogsetResponse
     * @throws TencentCloudSDKException
     */
    public ModifyLogsetResponse ModifyLogset(ModifyLogsetRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyLogset", ModifyLogsetResponse.class);
    }

    /**
     *修改机器组。
注意：修改接口直接覆盖历史数据，改为本次合法入参数据，请谨慎调用此接口。
     * @param req ModifyMachineGroupRequest
     * @return ModifyMachineGroupResponse
     * @throws TencentCloudSDKException
     */
    public ModifyMachineGroupResponse ModifyMachineGroup(ModifyMachineGroupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyMachineGroup", ModifyMachineGroupResponse.class);
    }

    /**
     *创建指标采集配置
     * @param req ModifyMetricConfigRequest
     * @return ModifyMetricConfigResponse
     * @throws TencentCloudSDKException
     */
    public ModifyMetricConfigResponse ModifyMetricConfig(ModifyMetricConfigRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyMetricConfig", ModifyMetricConfigResponse.class);
    }

    /**
     *修改指标订阅配置
     * @param req ModifyMetricSubscribeRequest
     * @return ModifyMetricSubscribeResponse
     * @throws TencentCloudSDKException
     */
    public ModifyMetricSubscribeResponse ModifyMetricSubscribe(ModifyMetricSubscribeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyMetricSubscribe", ModifyMetricSubscribeResponse.class);
    }

    /**
     *修改网络应用
     * @param req ModifyNetworkApplicationRequest
     * @return ModifyNetworkApplicationResponse
     * @throws TencentCloudSDKException
     */
    public ModifyNetworkApplicationResponse ModifyNetworkApplication(ModifyNetworkApplicationRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyNetworkApplication", ModifyNetworkApplicationResponse.class);
    }

    /**
     *该接口用于修改通知内容配置
     * @param req ModifyNoticeContentRequest
     * @return ModifyNoticeContentResponse
     * @throws TencentCloudSDKException
     */
    public ModifyNoticeContentResponse ModifyNoticeContent(ModifyNoticeContentRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyNoticeContent", ModifyNoticeContentResponse.class);
    }

    /**
     *本接口用于修改定时预聚合任务
     * @param req ModifyRecordingRuleTaskRequest
     * @return ModifyRecordingRuleTaskResponse
     * @throws TencentCloudSDKException
     */
    public ModifyRecordingRuleTaskResponse ModifyRecordingRuleTask(ModifyRecordingRuleTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyRecordingRuleTask", ModifyRecordingRuleTaskResponse.class);
    }

    /**
     *通过yaml文件修改指标预聚合任务
     * @param req ModifyRecordingRuleYamlTaskRequest
     * @return ModifyRecordingRuleYamlTaskResponse
     * @throws TencentCloudSDKException
     */
    public ModifyRecordingRuleYamlTaskResponse ModifyRecordingRuleYamlTask(ModifyRecordingRuleYamlTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyRecordingRuleYamlTask", ModifyRecordingRuleYamlTaskResponse.class);
    }

    /**
     *修改RemoteWrite任务
     * @param req ModifyRemoteWriteTaskRequest
     * @return ModifyRemoteWriteTaskResponse
     * @throws TencentCloudSDKException
     */
    public ModifyRemoteWriteTaskResponse ModifyRemoteWriteTask(ModifyRemoteWriteTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyRemoteWriteTask", ModifyRemoteWriteTaskResponse.class);
    }

    /**
     *编辑工作区基本信息。支持改名（仍需保持租户内唯一）和修改描述，主题地域 Region 不可修改。
     * @param req ModifyResourceGraphRequest
     * @return ModifyResourceGraphResponse
     * @throws TencentCloudSDKException
     */
    public ModifyResourceGraphResponse ModifyResourceGraph(ModifyResourceGraphRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyResourceGraph", ModifyResourceGraphResponse.class);
    }

    /**
     *修改资源图谱实体与日志主题关系
     * @param req ModifyResourceGraphEntityTopicsRelationRequest
     * @return ModifyResourceGraphEntityTopicsRelationResponse
     * @throws TencentCloudSDKException
     */
    public ModifyResourceGraphEntityTopicsRelationResponse ModifyResourceGraphEntityTopicsRelation(ModifyResourceGraphEntityTopicsRelationRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyResourceGraphEntityTopicsRelation", ModifyResourceGraphEntityTopicsRelationResponse.class);
    }

    /**
     *编辑已接入云产品的实例选择、eBPF 规则、日志主题配置。
     * @param req ModifyResourceGraphProductIngestTaskRequest
     * @return ModifyResourceGraphProductIngestTaskResponse
     * @throws TencentCloudSDKException
     */
    public ModifyResourceGraphProductIngestTaskResponse ModifyResourceGraphProductIngestTask(ModifyResourceGraphProductIngestTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyResourceGraphProductIngestTask", ModifyResourceGraphProductIngestTaskResponse.class);
    }

    /**
     *本接口用于修改aws导入任务
     * @param req ModifyS3RechargeRequest
     * @return ModifyS3RechargeResponse
     * @throws TencentCloudSDKException
     */
    public ModifyS3RechargeResponse ModifyS3Recharge(ModifyS3RechargeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyS3Recharge", ModifyS3RechargeResponse.class);
    }

    /**
     *本接口用于修改定时SQL分析任务
     * @param req ModifyScheduledSqlRequest
     * @return ModifyScheduledSqlResponse
     * @throws TencentCloudSDKException
     */
    public ModifyScheduledSqlResponse ModifyScheduledSql(ModifyScheduledSqlRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyScheduledSql", ModifyScheduledSqlResponse.class);
    }

    /**
     *修改查询视图
     * @param req ModifySearchViewRequest
     * @return ModifySearchViewResponse
     * @throws TencentCloudSDKException
     */
    public ModifySearchViewResponse ModifySearchView(ModifySearchViewRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifySearchView", ModifySearchViewResponse.class);
    }

    /**
     *修改现有的投递规则，客户如果使用此接口，需要自行处理CLS对指定bucket的写权限。
     * @param req ModifyShipperRequest
     * @return ModifyShipperResponse
     * @throws TencentCloudSDKException
     */
    public ModifyShipperResponse ModifyShipper(ModifyShipperRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyShipper", ModifyShipperResponse.class);
    }

    /**
     *修改splunk投递任务相关信息
     * @param req ModifySplunkDeliverRequest
     * @return ModifySplunkDeliverResponse
     * @throws TencentCloudSDKException
     */
    public ModifySplunkDeliverResponse ModifySplunkDeliver(ModifySplunkDeliverRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifySplunkDeliver", ModifySplunkDeliverResponse.class);
    }

    /**
     *本接口用于修改日志或指标主题。
     * @param req ModifyTopicRequest
     * @return ModifyTopicResponse
     * @throws TencentCloudSDKException
     */
    public ModifyTopicResponse ModifyTopic(ModifyTopicRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyTopic", ModifyTopicResponse.class);
    }

    /**
     *该接口用于修改告警渠道回调配置。
     * @param req ModifyWebCallbackRequest
     * @return ModifyWebCallbackResponse
     * @throws TencentCloudSDKException
     */
    public ModifyWebCallbackResponse ModifyWebCallback(ModifyWebCallbackRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyWebCallback", ModifyWebCallbackResponse.class);
    }

    /**
     *本接口用于创建OpenClaw依赖的资源与索引
     * @param req OpenClawServiceRequest
     * @return OpenClawServiceResponse
     * @throws TencentCloudSDKException
     */
    public OpenClawServiceResponse OpenClawService(OpenClawServiceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "OpenClawService", OpenClawServiceResponse.class);
    }

    /**
     *开通日志服务
API 中 Region 填写任意一个地域均可开通所有地域的 CLS，建议使用广州(ap-guangzhou)
     * @param req OpenClsServiceRequest
     * @return OpenClsServiceResponse
     * @throws TencentCloudSDKException
     */
    public OpenClsServiceResponse OpenClsService(OpenClsServiceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "OpenClsService", OpenClsServiceResponse.class);
    }

    /**
     *打开Kafka协议消费功能
     * @param req OpenKafkaConsumerRequest
     * @return OpenKafkaConsumerResponse
     * @throws TencentCloudSDKException
     */
    public OpenKafkaConsumerResponse OpenKafkaConsumer(OpenKafkaConsumerRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "OpenKafkaConsumer", OpenKafkaConsumerResponse.class);
    }

    /**
     *本接口用于预览Kafka数据订阅任务客户日志信息
     * @param req PreviewKafkaRechargeRequest
     * @return PreviewKafkaRechargeResponse
     * @throws TencentCloudSDKException
     */
    public PreviewKafkaRechargeResponse PreviewKafkaRecharge(PreviewKafkaRechargeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "PreviewKafkaRecharge", PreviewKafkaRechargeResponse.class);
    }

    /**
     *查询指定时刻指标的最新值。
如果该时刻向前推5分钟内均无指标数据，则无相应的查询结果。
     * @param req QueryMetricRequest
     * @return QueryMetricResponse
     * @throws TencentCloudSDKException
     */
    public QueryMetricResponse QueryMetric(QueryMetricRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "QueryMetric", QueryMetricResponse.class);
    }

    /**
     *查询指定时间范围内指标的变化趋势
     * @param req QueryRangeMetricRequest
     * @return QueryRangeMetricResponse
     * @throws TencentCloudSDKException
     */
    public QueryRangeMetricResponse QueryRangeMetric(QueryRangeMetricRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "QueryRangeMetric", QueryRangeMetricResponse.class);
    }

    /**
     *重试资源图谱
     * @param req RetryResourceGraphRequest
     * @return RetryResourceGraphResponse
     * @throws TencentCloudSDKException
     */
    public RetryResourceGraphResponse RetryResourceGraph(RetryResourceGraphRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RetryResourceGraph", RetryResourceGraphResponse.class);
    }

    /**
     *重试初始化资源图谱工作区
     * @param req RetryResourceGraphProductIngestTaskRequest
     * @return RetryResourceGraphProductIngestTaskResponse
     * @throws TencentCloudSDKException
     */
    public RetryResourceGraphProductIngestTaskResponse RetryResourceGraphProductIngestTask(RetryResourceGraphProductIngestTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RetryResourceGraphProductIngestTask", RetryResourceGraphProductIngestTaskResponse.class);
    }

    /**
     *重试失败的投递任务
     * @param req RetryShipperTaskRequest
     * @return RetryShipperTaskResponse
     * @throws TencentCloudSDKException
     */
    public RetryShipperTaskResponse RetryShipperTask(RetryShipperTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RetryShipperTask", RetryShipperTaskResponse.class);
    }

    /**
     *本接口用于预览cos导入信息
     * @param req SearchCosRechargeInfoRequest
     * @return SearchCosRechargeInfoResponse
     * @throws TencentCloudSDKException
     */
    public SearchCosRechargeInfoResponse SearchCosRechargeInfo(SearchCosRechargeInfoRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "SearchCosRechargeInfo", SearchCosRechargeInfoResponse.class);
    }

    /**
     *此接口用于预览仪表盘订阅
     * @param req SearchDashboardSubscribeRequest
     * @return SearchDashboardSubscribeResponse
     * @throws TencentCloudSDKException
     */
    public SearchDashboardSubscribeResponse SearchDashboardSubscribe(SearchDashboardSubscribeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "SearchDashboardSubscribe", SearchDashboardSubscribeResponse.class);
    }

    /**
     *本接口用于检索分析日志，使用该接口时请注意如下事项：
1. 该接口除受默认接口请求频率限制外，针对单个日志主题，查询并发数不能超过15。
2. API返回数据包最大49MB，建议启用 gzip 压缩（HTTP Request Header Accept-Encoding:gzip）。
     * @param req SearchLogRequest
     * @return SearchLogResponse
     * @throws TencentCloudSDKException
     */
    public SearchLogResponse SearchLog(SearchLogRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "SearchLog", SearchLogResponse.class);
    }

    /**
     *本接口用于预览aws导入信息
     * @param req SearchS3RechargeInfoRequest
     * @return SearchS3RechargeInfoResponse
     * @throws TencentCloudSDKException
     */
    public SearchS3RechargeInfoResponse SearchS3RechargeInfo(SearchS3RechargeInfoRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "SearchS3RechargeInfo", SearchS3RechargeInfoResponse.class);
    }

    /**
     *消费组心跳
     * @param req SendConsumerHeartbeatRequest
     * @return SendConsumerHeartbeatResponse
     * @throws TencentCloudSDKException
     */
    public SendConsumerHeartbeatResponse SendConsumerHeartbeat(SendConsumerHeartbeatRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "SendConsumerHeartbeat", SendConsumerHeartbeatResponse.class);
    }

    /**
     *该接口已废弃，如需修改分区数量，请使用ModifyTopic接口。
     * @param req SplitPartitionRequest
     * @return SplitPartitionResponse
     * @throws TencentCloudSDKException
     */
    public SplitPartitionResponse SplitPartition(SplitPartitionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "SplitPartition", SplitPartitionResponse.class);
    }

    /**
     *## 提示
为了保障您日志数据的可靠性以及更高效地使用日志服务，建议您使用CLS优化后的接口[上传结构化日志](https://cloud.tencent.com/document/product/614/16873)。

同时我们给此接口专门优化定制了多个语言版本的SDK供您选择，SDK提供统一的异步发送、资源控制、自动重试、优雅关闭、感知上报等功能，使上报日志功能更完善，详情请参考[SDK采集](https://cloud.tencent.com/document/product/614/67157)。

同时云API上传日志接口也支持同步上传日志数据，如果您选择继续使用此接口请参考下文。

## 功能描述

本接口用于将日志写入到指定的日志主题。

#### 输入参数(pb二进制流，位于body中)

| 字段名       | 类型    | 位置 | 必须 | 含义                                                         |
| ------------ | ------- | ---- | ---- | ------------------------------------------------------------ |
| logGroupList | message | pb   | 是   | logGroup 列表，封装好的日志组列表内容，建议 logGroup 数量不要超过5个 |

LogGroup 说明：

| 字段名      | 是否必选 | 含义                                                         |
| ----------- | -------- | ------------------------------------------------------------ |
| logs        | 是       | 日志数组，表示有多个 Log 组成的集合，一个 Log 表示一条日志，一个 LogGroup 中 Log 个数不能超过10000 |
| contextFlow | 否       | LogGroup 的唯一ID，需要使用上下文功能时传入。格式："{上下文ID}-{LogGroupID}"。<br>上下文ID：唯一标识一个上下文（连续滚动的一系列日志文件，或者是需要保序的一系列日志），16进制64位整型字符串。<br>LogGroupID：连续递增的一串整型，16进制64位整型字符串。样例："102700A66102516A-59F59"。                        |
| filename    | 否       | 日志文件名                                                   |
| source      | 否       | 日志来源，一般使用机器 IP 作为标识                           |
| logTags     | 否       | 日志的标签列表                                               |

Log 说明：

| 字段名   | 是否必选 | 含义                                                         |
| -------- | -------- | ------------------------------------------------------------ |
| time     | 是       | 日志时间（Unix 格式时间戳），支持秒、毫秒、微秒，建议采用毫秒      |
| contents | 否       | key-value 格式的日志内容，表示一条日志里的多个 key-value 组合 |

Content 说明：

| 字段名 | 是否必选 | 含义                                                         |
| ------ | -------- | ------------------------------------------------------------ |
| key    | 是       | 单条日志里某个字段组的 key 值，不能以`_`开头                 |
| value  | 是       | 单条日志某个字段组的 value 值，单条日志 value 不能超过1MB，LogGroup 中所有 value 总和不能超过5MB |

LogTag 说明：

| 字段名 | 是否必选 | 含义                             |
| ------ | -------- | -------------------------------- |
| key    | 是       | 自定义的标签 key                 |
| value  | 是       | 自定义的标签 key 对应的 value 值 |

## PB 编译示例

本示例将说明如何使用官方 protoc 编译工具将 PB 描述文件 编译生成为 C++ 语言可调用的上传日志接口。

> ?目前 protoc 官方支持 Java、C++、Python 等语言的编译，详情请参见 [protoc](https://github.com/protocolbuffers/protobuf)。

#### 1. 安装 Protocol Buffer

下载 [Protocol Buffer](https://main.qcloudimg.com/raw/d7810aaf8b3073fbbc9d4049c21532aa/protobuf-2.6.1.tar.gz) ，解压并安装。示例版本为 protobuf 2.6.1，环境为 Centos 7.3 系统。 解压`protobuf-2.6.1.tar.gz`压缩包至`/usr/local`目录并进入该目录，执行命令如下：

```
tar -zxvf protobuf-2.6.1.tar.gz -C /usr/local/ && cd /usr/local/protobuf-2.6.1
```

开始编译和安装，配置环境变量，执行命令如下：

```
[root@VM_0_8_centos protobuf-2.6.1]# ./configure 
[root@VM_0_8_centos protobuf-2.6.1]# make && make install
[root@VM_0_8_centos protobuf-2.6.1]# export PATH=$PATH:/usr/local/protobuf-2.6.1/bin
```

编译成功后，您可以使用以下命令查看版本：

```
[root@VM_0_8_centos protobuf-2.6.1]# protoc --version
liprotoc 2.6.1
```

#### 2. 创建 PB 描述文件

PB 描述文件是通信双方约定的数据交换格式，上传日志时须将规定的协议格式编译成对应语言版本的调用接口，然后添加到工程代码里，详情请参见 [protoc](https://github.com/protocolbuffers/protobuf) 。

以日志服务所规定的 PB 数据格式内容为准， 在本地创建 PB 消息描述文件 cls.proto。

> !PB 描述文件内容不可更改，且文件名须以`.proto`结尾。

cls.proto 内容（PB 描述文件）如下：

```
package cls;

message Log
{
    message Content
    {
        required string key   = 1; // 每组字段的 key
        required string value = 2; // 每组字段的 value
    }
    required int64   time     = 1; // 时间戳，UNIX时间格式
    repeated Content contents = 2; // 一条日志里的多个kv组合
}

message LogTag
{
    required string key       = 1;
    required string value     = 2;
}

message LogGroup
{
    repeated Log    logs        = 1; // 多条日志合成的日志数组
    optional string contextFlow = 2; // 目前暂无效用
    optional string filename    = 3; // 日志文件名
    optional string source      = 4; // 日志来源，一般使用机器IP
    repeated LogTag logTags     = 5;
}

message LogGroupList
{
    repeated LogGroup logGroupList = 1; // 日志组列表
}
```

#### 3. 编译生成

此例中，使用 proto 编译器生成 C++ 语言的文件，在 cls.proto 文件的同一目录下，执行如下编译命令：

```
protoc --cpp_out=./ ./cls.proto 
```

> ?`--cpp_out=./`表示编译成 cpp 格式并输出当前目录下，`./cls.proto`表示位于当前目录下的 cls.proto 描述文件。

编译成功后，会输出对应语言的代码文件。此例会生成 cls.pb.h 头文件和 [cls.pb.cc](http://cls.pb.cc) 代码实现文件，如下所示：

```
[root@VM_0_8_centos protobuf-2.6.1]# protoc --cpp_out=./ ./cls.proto
[root@VM_0_8_centos protobuf-2.6.1]# ls
cls.pb.cc cls.pb.h cls.proto
```

#### 4. 调用

将生成的 cls.pb.h 头文件引入代码中，调用接口进行数据格式封装。
     * @param req UploadLogRequest
     * @return UploadLogResponse
     * @throws TencentCloudSDKException
     */
    public UploadLogResponse UploadLog(UploadLogRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UploadLog", UploadLogResponse.class);
    }

}
