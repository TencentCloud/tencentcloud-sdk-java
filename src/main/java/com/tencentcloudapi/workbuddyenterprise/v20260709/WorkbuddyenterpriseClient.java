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
package com.tencentcloudapi.workbuddyenterprise.v20260709;

import java.lang.reflect.Type;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.tencentcloudapi.common.exception.TencentCloudSDKException;
import com.tencentcloudapi.common.AbstractClient;
import com.tencentcloudapi.common.profile.ClientProfile;
import com.tencentcloudapi.common.JsonResponseModel;
import com.tencentcloudapi.common.Credential;
import com.tencentcloudapi.workbuddyenterprise.v20260709.models.*;

public class WorkbuddyenterpriseClient extends AbstractClient{
    private static String endpoint = "workbuddyenterprise.tencentcloudapi.com";
    private static String service = "workbuddyenterprise";
    private static String version = "2026-07-09";

    public WorkbuddyenterpriseClient(Credential credential, String region) {
        this(credential, region, new ClientProfile());
    }

    public WorkbuddyenterpriseClient(Credential credential, String region, ClientProfile profile) {
        super(WorkbuddyenterpriseClient.endpoint, WorkbuddyenterpriseClient.version, credential, region, profile);
    }

    /**
     *把外部 agent 绑定到某 managed agent
     * @param req BindExternalAgentRequest
     * @return BindExternalAgentResponse
     * @throws TencentCloudSDKException
     */
    public BindExternalAgentResponse BindExternalAgent(BindExternalAgentRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "BindExternalAgent", BindExternalAgentResponse.class);
    }

    /**
     *创建一个新的 Managed Agent，同时自动生成 default 版本。配置采用 Manifest v2.0。

Manifest v2.0结构见数据结构 AgentManifest，字段明细与校验规则见[《Agent Manifest 字段说明》](https://cloud.tencent.com/document/product/1831/139534)。
     * @param req CreateAgentRequest
     * @return CreateAgentResponse
     * @throws TencentCloudSDKException
     */
    public CreateAgentResponse CreateAgent(CreateAgentRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateAgent", CreateAgentResponse.class);
    }

    /**
     *按 Scope 提交一条自然语言修改指令，立即返回受理状态，最终结果通过 DescribeAgentMemorySummary 的 LatestEdit 查看。Scope=AGENT 仅创建人与管理员；Scope=USER 修改调用者本人的个人记忆，本人尚无记忆时直接返回 NO_CHANGE 且不创建 Space。同一 Space 的修改串行排队。记忆已关闭的 Agent 不接受修改。
     * @param req CreateAgentMemoryEditRequest
     * @return CreateAgentMemoryEditResponse
     * @throws TencentCloudSDKException
     */
    public CreateAgentMemoryEditResponse CreateAgentMemoryEdit(CreateAgentMemoryEditRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateAgentMemoryEdit", CreateAgentMemoryEditResponse.class);
    }

    /**
     *整轮批准或驳回，仅 Agent 创建人与管理员可调用。批准发布所有未被单条驳回的变更，整轮驳回全部不发布。提交时实时校验：这一轮必须仍在待审；批准时重新拉取变更，确认没有未确认的冲突组（整轮驳回不受限）。批准不等于已写入：受理时 Status 恒为 SUBMITTING，后台跟踪到 SUCCEEDED 才算生效。同一轮的修正与审批按序处理；ClientToken 防止重复点击产生两次审批。记忆已关闭的 Agent 不接受审批。
     * @param req CreateAgentMemoryEvolutionReviewRequest
     * @return CreateAgentMemoryEvolutionReviewResponse
     * @throws TencentCloudSDKException
     */
    public CreateAgentMemoryEvolutionReviewResponse CreateAgentMemoryEvolutionReview(CreateAgentMemoryEvolutionReviewRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateAgentMemoryEvolutionReview", CreateAgentMemoryEvolutionReviewResponse.class);
    }

    /**
     *按 Scope 导入文本：后端切分（每段不超过 9000 个字符）并按顺序逐段写入，立即返回受理结果，进度通过 DescribeAgentMemorySummary 的 LatestImport 查看。Content 最多 100000 个 Unicode 字符，切分后最多 50 段。同一 Space 上一次导入未结束时返回 ResourceInUse.MemoryImportRunning。重试：重新提交同一段文本即可，24 小时内已成功的段由平台去重复用，只重写失败的段。
     * @param req CreateAgentMemoryImportRequest
     * @return CreateAgentMemoryImportResponse
     * @throws TencentCloudSDKException
     */
    public CreateAgentMemoryImportResponse CreateAgentMemoryImport(CreateAgentMemoryImportRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateAgentMemoryImport", CreateAgentMemoryImportResponse.class);
    }

    /**
     *为指定 Agent 创建新的会话，返回会话 ID 和聊天凭证。
     * @param req CreateAgentSessionRequest
     * @return CreateAgentSessionResponse
     * @throws TencentCloudSDKException
     */
    public CreateAgentSessionResponse CreateAgentSession(CreateAgentSessionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateAgentSession", CreateAgentSessionResponse.class);
    }

    /**
     *完全新建版本：外部准备完整 Manifest 后直接传入，不引用任何已有版本。
Manifest v2.0结构见数据结构 AgentManifest，字段明细与校验规则见[《Agent Manifest 字段说明》](https://cloud.tencent.com/document/product/1831/139534)。
     * @param req CreateAgentVersionRequest
     * @return CreateAgentVersionResponse
     * @throws TencentCloudSDKException
     */
    public CreateAgentVersionResponse CreateAgentVersion(CreateAgentVersionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateAgentVersion", CreateAgentVersionResponse.class);
    }

    /**
     *基于源版本创建新版本：Manifest / Model / Description 传入即整体覆盖，未传则沿用源版本。
     * @param req CreateAgentVersionFromSourceRequest
     * @return CreateAgentVersionFromSourceResponse
     * @throws TencentCloudSDKException
     */
    public CreateAgentVersionFromSourceResponse CreateAgentVersionFromSource(CreateAgentVersionFromSourceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateAgentVersionFromSource", CreateAgentVersionFromSourceResponse.class);
    }

    /**
     *创建自动化任务。AgentConfig 由上游传入，managed-agent 仅做协议透传。
     * @param req CreateScheduledTaskRequest
     * @return CreateScheduledTaskResponse
     * @throws TencentCloudSDKException
     */
    public CreateScheduledTaskResponse CreateScheduledTask(CreateScheduledTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateScheduledTask", CreateScheduledTaskResponse.class);
    }

    /**
     *删除指定的 Agent 及其所有版本。删除后不可恢复。
     * @param req DeleteAgentRequest
     * @return DeleteAgentResponse
     * @throws TencentCloudSDKException
     */
    public DeleteAgentResponse DeleteAgent(DeleteAgentRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteAgent", DeleteAgentResponse.class);
    }

    /**
     *删除指定的自动化任务。删除后不可恢复。
     * @param req DeleteScheduledTaskRequest
     * @return DeleteScheduledTaskResponse
     * @throws TencentCloudSDKException
     */
    public DeleteScheduledTaskResponse DeleteScheduledTask(DeleteScheduledTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteScheduledTask", DeleteScheduledTaskResponse.class);
    }

    /**
     *删除指定的物料，删除后不可恢复。
     * @param req DeleteSessionArtifactListRequest
     * @return DeleteSessionArtifactListResponse
     * @throws TencentCloudSDKException
     */
    public DeleteSessionArtifactListResponse DeleteSessionArtifactList(DeleteSessionArtifactListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteSessionArtifactList", DeleteSessionArtifactListResponse.class);
    }

    /**
     *查询单个 Agent 的详细信息，包括基础配置和路由配置。
     * @param req DescribeAgentRequest
     * @return DescribeAgentResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAgentResponse DescribeAgent(DescribeAgentRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAgent", DescribeAgentResponse.class);
    }

    /**
     *查询当前企业的 Agent 列表，支持分页、过滤和排序。
     * @param req DescribeAgentListRequest
     * @return DescribeAgentListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAgentListResponse DescribeAgentList(DescribeAgentListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAgentList", DescribeAgentListResponse.class);
    }

    /**
     *审批详情：变更列表、冲突组、单条驳回状态与审批历史，仅 Agent 创建人与管理员可调用。变更由服务端向 kinfra 拉全后在内存里分页（Offset / Limit 分页的是 ChangeSet），并顺带刷新计数。待审的记录读取变更失败时直接返回 ResourceUnavailable.MemoryBackend；已结束的记录读取失败时 ChangesUnavailable=true。来源只含脱敏后的 domain / topic，不返回来源 Space。
     * @param req DescribeAgentMemoryEvolutionRequest
     * @return DescribeAgentMemoryEvolutionResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAgentMemoryEvolutionResponse DescribeAgentMemoryEvolution(DescribeAgentMemoryEvolutionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAgentMemoryEvolution", DescribeAgentMemoryEvolutionResponse.class);
    }

    /**
     *该版本的进化记录，仅 Agent 创建人与管理员可调用。打开时服务端先立即向 kinfra 拉取一次（按 Space 限频，拉取失败不影响列表，返回已有数据）。Status=PENDING_REVIEW 时的 TotalCount 是“进化记录”页签红点的数据源。记忆关闭时仍可查看已有记录。
     * @param req DescribeAgentMemoryEvolutionListRequest
     * @return DescribeAgentMemoryEvolutionListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAgentMemoryEvolutionListResponse DescribeAgentMemoryEvolutionList(DescribeAgentMemoryEvolutionListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAgentMemoryEvolutionList", DescribeAgentMemoryEvolutionListResponse.class);
    }

    /**
     *一次返回该版本两级记忆的概览，以及最近一次对话修改与最近一次导入。Agent 级（AgentMemory）仅创建人与管理员可见，其他人只返回 Visible=false 且不含任何内容；个人级（UserMemory）恒为调用者本人，管理员也看不到他人的。只读平台已保存的概览，不触发重新生成，不创建 Space。记忆关闭时已有概览照常返回并带 MemoryEnabled=false。
     * @param req DescribeAgentMemorySummaryRequest
     * @return DescribeAgentMemorySummaryResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAgentMemorySummaryResponse DescribeAgentMemorySummary(DescribeAgentMemorySummaryRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAgentMemorySummary", DescribeAgentMemorySummaryResponse.class);
    }

    /**
     *查询单个 Agent 会话详情：返回会话基础信息（会话名称 / Agent / 版本 / 状态 / 来源 / 发起人）与可用的聊天接入点列表（EndpointSet）。数据面鉴权走 DescribeUserAccessToken 的用户级访问令牌。
     * @param req DescribeAgentSessionRequest
     * @return DescribeAgentSessionResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAgentSessionResponse DescribeAgentSession(DescribeAgentSessionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAgentSession", DescribeAgentSessionResponse.class);
    }

    /**
     *分页查询企业下所有会话（跨 Agent）：支持按 SessionId / Status / AgentId / UserId 过滤，按创建 / 更新时间排序，返回会话摘要列表。
     * @param req DescribeAgentSessionListRequest
     * @return DescribeAgentSessionListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAgentSessionListResponse DescribeAgentSessionList(DescribeAgentSessionListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAgentSessionList", DescribeAgentSessionListResponse.class);
    }

    /**
     *查询单个版本的详细信息，包括 Manifest、Model、状态等。
     * @param req DescribeAgentVersionRequest
     * @return DescribeAgentVersionResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAgentVersionResponse DescribeAgentVersion(DescribeAgentVersionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAgentVersion", DescribeAgentVersionResponse.class);
    }

    /**
     *查询指定 Agent 下的版本列表，支持分页和版本类型过滤。
     * @param req DescribeAgentVersionListRequest
     * @return DescribeAgentVersionListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAgentVersionListResponse DescribeAgentVersionList(DescribeAgentVersionListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAgentVersionList", DescribeAgentVersionListResponse.class);
    }

    /**
     *查询当前企业的内置模型列表，支持分页与过滤，内置模型由平台预置，企业可按需启用/停用。过滤字段支持：ModelId（模型ID，模糊）、Name（模型名称，模糊）、Vendor（供应商，模糊）、Status（状态，精确：enabled/disabled）。出参中的 SupportsThinking、ThinkingLevels、DefaultThinkingLevel、CanDisableThinking 描述模型的思考能力，用于配置 Agent 版本 Manifest 中的 thinking。
     * @param req DescribeBuiltinModelListRequest
     * @return DescribeBuiltinModelListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeBuiltinModelListResponse DescribeBuiltinModelList(DescribeBuiltinModelListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeBuiltinModelList", DescribeBuiltinModelListResponse.class);
    }

    /**
     *查询指定企业下的连接器列表（PageNumber/PageSize 分页，支持名称模糊与状态、来源过滤）。
     * @param req DescribeConnectorListRequest
     * @return DescribeConnectorListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeConnectorListResponse DescribeConnectorList(DescribeConnectorListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeConnectorList", DescribeConnectorListResponse.class);
    }

    /**
     *分页查询 Expert 列表，支持关键词、分类、发布状态过滤。
     * @param req DescribeExpertListRequest
     * @return DescribeExpertListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeExpertListResponse DescribeExpertList(DescribeExpertListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeExpertList", DescribeExpertListResponse.class);
    }

    /**
     *查询某 managed agent 绑定的单个外部 agent 详情
     * @param req DescribeExternalAgentRequest
     * @return DescribeExternalAgentResponse
     * @throws TencentCloudSDKException
     */
    public DescribeExternalAgentResponse DescribeExternalAgent(DescribeExternalAgentRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeExternalAgent", DescribeExternalAgentResponse.class);
    }

    /**
     *列某 managed agent 绑定的外部 agent 列表
     * @param req DescribeExternalAgentListRequest
     * @return DescribeExternalAgentListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeExternalAgentListResponse DescribeExternalAgentList(DescribeExternalAgentListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeExternalAgentList", DescribeExternalAgentListResponse.class);
    }

    /**
     *跨 Agent 的待审列表：调用者作为创建人或管理员、且已开启记忆的所有 Agent 下的进化记录，供管理台首页待办与侧栏角标使用。云下普通成员只看自己创建的 Agent，超管与云上调用者不收敛。数据来自 WMA 待办表，不实时查询 kinfra，最多滞后一个发现周期（默认 15 分钟加抖动）。角标取数传 Limit=1 只读 TotalCount（Limit=0 按默认 20 条处理）。
     * @param req DescribeMemoryEvolutionReviewListRequest
     * @return DescribeMemoryEvolutionReviewListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeMemoryEvolutionReviewListResponse DescribeMemoryEvolutionReviewList(DescribeMemoryEvolutionReviewListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeMemoryEvolutionReviewList", DescribeMemoryEvolutionReviewListResponse.class);
    }

    /**
     *按 Session 分页查询消息事件
     * @param req DescribeMessageEventListRequest
     * @return DescribeMessageEventListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeMessageEventListResponse DescribeMessageEventList(DescribeMessageEventListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeMessageEventList", DescribeMessageEventListResponse.class);
    }

    /**
     *查询单个自动化任务的详细信息。
     * @param req DescribeScheduledTaskRequest
     * @return DescribeScheduledTaskResponse
     * @throws TencentCloudSDKException
     */
    public DescribeScheduledTaskResponse DescribeScheduledTask(DescribeScheduledTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeScheduledTask", DescribeScheduledTaskResponse.class);
    }

    /**
     *分页查询自动化任务列表，支持按任务名称、状态、Agent 过滤。
     * @param req DescribeScheduledTaskListRequest
     * @return DescribeScheduledTaskListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeScheduledTaskListResponse DescribeScheduledTaskList(DescribeScheduledTaskListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeScheduledTaskList", DescribeScheduledTaskListResponse.class);
    }

    /**
     *查询单条自动化任务执行日志的详细信息。
     * @param req DescribeScheduledTaskLogRequest
     * @return DescribeScheduledTaskLogResponse
     * @throws TencentCloudSDKException
     */
    public DescribeScheduledTaskLogResponse DescribeScheduledTaskLog(DescribeScheduledTaskLogRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeScheduledTaskLog", DescribeScheduledTaskLogResponse.class);
    }

    /**
     *分页查询自动化任务执行日志列表，支持状态和时间范围过滤，可选返回聚合统计。
     * @param req DescribeScheduledTaskLogListRequest
     * @return DescribeScheduledTaskLogListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeScheduledTaskLogListResponse DescribeScheduledTaskLogList(DescribeScheduledTaskLogListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeScheduledTaskLogList", DescribeScheduledTaskLogListResponse.class);
    }

    /**
     *获取会话物料下载链接。
     * @param req DescribeSessionArtifactDownloadUrlRequest
     * @return DescribeSessionArtifactDownloadUrlResponse
     * @throws TencentCloudSDKException
     */
    public DescribeSessionArtifactDownloadUrlResponse DescribeSessionArtifactDownloadUrl(DescribeSessionArtifactDownloadUrlRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeSessionArtifactDownloadUrl", DescribeSessionArtifactDownloadUrlResponse.class);
    }

    /**
     *分页查询会话物料列表。
     * @param req DescribeSessionArtifactListRequest
     * @return DescribeSessionArtifactListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeSessionArtifactListResponse DescribeSessionArtifactList(DescribeSessionArtifactListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeSessionArtifactList", DescribeSessionArtifactListResponse.class);
    }

    /**
     *分页查询 Skill 列表，支持关键词、分类、发布状态过滤。
     * @param req DescribeSkillListRequest
     * @return DescribeSkillListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeSkillListResponse DescribeSkillList(DescribeSkillListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeSkillList", DescribeSkillListResponse.class);
    }

    /**
     *根据调用者的 Uin / SubAccountUin 调用 OneID 换取用户级 access_token。换取到的 token 是 OneID 用户身份的短期凭证，供调用方以用户身份访问 OneID 开平接口。默认开启 JIT，SubAccountUin 不存在时自动在目标企业下创建影子用户。
     * @param req DescribeUserAccessTokenRequest
     * @return DescribeUserAccessTokenResponse
     * @throws TencentCloudSDKException
     */
    public DescribeUserAccessTokenResponse DescribeUserAccessToken(DescribeUserAccessTokenRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeUserAccessToken", DescribeUserAccessTokenResponse.class);
    }

    /**
     *将指定会话迁移到目标版本。SessionID / RuntimeID 保持不变，通过 AgentOS UpdateSession 在原沙箱上更新 manifest 到新版本；AgentId 必须与原 Session 一致（禁止跨 Agent 迁移）；ChatToken 复用旧值不轮转。
     * @param req MigrateAgentSessionRequest
     * @return MigrateAgentSessionResponse
     * @throws TencentCloudSDKException
     */
    public MigrateAgentSessionResponse MigrateAgentSession(MigrateAgentSessionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "MigrateAgentSession", MigrateAgentSessionResponse.class);
    }

    /**
     *修改 Agent 基础信息（名称、描述、头像）。AgentName / Description / AvatarUrl 均为可选，仅传递需要更新的字段。
     * @param req ModifyAgentRequest
     * @return ModifyAgentResponse
     * @throws TencentCloudSDKException
     */
    public ModifyAgentResponse ModifyAgent(ModifyAgentRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyAgent", ModifyAgentResponse.class);
    }

    /**
     *修改 Agent 的 A2A 配置。A2AEnabled 是 Agent 级唯一开关，与具体版本和流量分发策略无关。
     * @param req ModifyAgentA2AConfigRequest
     * @return ModifyAgentA2AConfigResponse
     * @throws TencentCloudSDKException
     */
    public ModifyAgentA2AConfigResponse ModifyAgentA2AConfig(ModifyAgentA2AConfigRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyAgentA2AConfig", ModifyAgentA2AConfigResponse.class);
    }

    /**
     *修正一条待审变更：标题与正文、冲突选边、驳回或取消驳回本条，仅 Agent 创建人与管理员可调用。Title / Body / Rejected 未传即不改，至少要有一项改动；RejectReason 只在 Rejected=true 时使用。这一轮必须仍在待审。修正与审批按 Run 串行，另一个操作进行中时返回 ResourceInUse.MemoryEvolutionBusy。成功后返回修正后的该条变更与重新拉全计算的计数。不开放 Domain / Topic 编辑。
     * @param req ModifyAgentMemoryEvolutionChangeRequest
     * @return ModifyAgentMemoryEvolutionChangeResponse
     * @throws TencentCloudSDKException
     */
    public ModifyAgentMemoryEvolutionChangeResponse ModifyAgentMemoryEvolutionChange(ModifyAgentMemoryEvolutionChangeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyAgentMemoryEvolutionChange", ModifyAgentMemoryEvolutionChangeResponse.class);
    }

    /**
     *覆盖式写入 Agent 路由配置（版本权重）。所有 VersionId 必须属于同一 Agent 且未弃用；允许空数组（下线 Agent 对外流量）；非空时权重总和须等于 1。
     * @param req ModifyAgentRoutingRequest
     * @return ModifyAgentRoutingResponse
     * @throws TencentCloudSDKException
     */
    public ModifyAgentRoutingResponse ModifyAgentRouting(ModifyAgentRoutingRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyAgentRouting", ModifyAgentRoutingResponse.class);
    }

    /**
     *修改会话名称、更新会话级配置，或两者同时进行。
     * @param req ModifyAgentSessionRequest
     * @return ModifyAgentSessionResponse
     * @throws TencentCloudSDKException
     */
    public ModifyAgentSessionResponse ModifyAgentSession(ModifyAgentSessionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyAgentSession", ModifyAgentSessionResponse.class);
    }

    /**
     *原地更新 default 或 test 版本的 Manifest / Model / Description / SandboxTemplateId / ConnectorSet，五个可选字段至少提供一个。ConnectorSet 为全量覆盖语义：缺省表示不改动连接器绑定；空数组表示解绑全部连接器。
Manifest v2.0结构见数据结构 AgentManifest，字段明细与校验规则见[《Agent Manifest 字段说明》](https://cloud.tencent.com/document/product/1831/139534)。
     * @param req ModifyAgentVersionRequest
     * @return ModifyAgentVersionResponse
     * @throws TencentCloudSDKException
     */
    public ModifyAgentVersionResponse ModifyAgentVersion(ModifyAgentVersionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyAgentVersion", ModifyAgentVersionResponse.class);
    }

    /**
     *部分更新自动化任务配置（Patch 语义：仅传递需要更新的字段），支持启停状态切换。
     * @param req ModifyScheduledTaskRequest
     * @return ModifyScheduledTaskResponse
     * @throws TencentCloudSDKException
     */
    public ModifyScheduledTaskResponse ModifyScheduledTask(ModifyScheduledTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyScheduledTask", ModifyScheduledTaskResponse.class);
    }

    /**
     *手动触发一次自动化任务执行，返回执行日志 ID。
     * @param req TriggerScheduledTaskRequest
     * @return TriggerScheduledTaskResponse
     * @throws TencentCloudSDKException
     */
    public TriggerScheduledTaskResponse TriggerScheduledTask(TriggerScheduledTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "TriggerScheduledTask", TriggerScheduledTaskResponse.class);
    }

    /**
     *解除外部 agent 与 managed agent 的绑定
     * @param req UnbindExternalAgentRequest
     * @return UnbindExternalAgentResponse
     * @throws TencentCloudSDKException
     */
    public UnbindExternalAgentResponse UnbindExternalAgent(UnbindExternalAgentRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UnbindExternalAgent", UnbindExternalAgentResponse.class);
    }

    /**
     *向已有会话上传一份附件。调用方需要具备该会话的写入权限。文件内容使用标准 Base64 编码，保存成功后返回产物 ID，可在该会话的下一条消息中引用。
     * @param req UploadSessionAttachmentRequest
     * @return UploadSessionAttachmentResponse
     * @throws TencentCloudSDKException
     */
    public UploadSessionAttachmentResponse UploadSessionAttachment(UploadSessionAttachmentRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UploadSessionAttachment", UploadSessionAttachmentResponse.class);
    }

}
