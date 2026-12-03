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
package com.tencentcloudapi.databuddy.v20260715.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateAnalysisSpaceRequest extends AbstractModel {

    /**
    * <p>工作空间 ID。可从当前 DataBuddy 工作空间上下文获取。</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>分析空间名称（必填；同企业同 workspace 下唯一；1.UTF-8 不超过255字节（大约85个汉字。2.不含含/或\。3.ASCII 控制字符范围（0-31和 127）。4.去掉首尾空格后不能是.或..）</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>分析空间描述（可选）</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>创建时同时绑定的资源列表，可选且不超过 30 条。支持 TABLE=数据表、SEMANTIC_MODEL=指标模型、ENTITY=本体实体、LOGICAL_VIEW=逻辑视图；每项传 ResourceType 和 ResourceId。</p>
    */
    @SerializedName("Resources")
    @Expose
    private AnalysisSpaceResourceItem [] Resources;

    /**
    * <p>示例问题列表（可选；最多 20 条，单条长度不超过 500 字符）</p>
    */
    @SerializedName("ExampleQuestions")
    @Expose
    private String [] ExampleQuestions;

    /**
    * <p>分析空间类型，枚举值：1=普通空间（默认），2=临时分析空间（DataBuddy 一次性会话等临时场景）</p>
    */
    @SerializedName("SpaceType")
    @Expose
    private Long SpaceType;

    /**
    * <p>TC资源选择计算资源id（通过listComputeResources接口获取）</p>
    */
    @SerializedName("ComputeResourceId")
    @Expose
    private String ComputeResourceId;

    /**
    * <p>计算资源类型标签（通过listComputeResources接口获取）</p>
    */
    @SerializedName("ClusterType")
    @Expose
    private String ClusterType;

    /**
    * <p>嵌出页首页图片 URL（可选；华莱士嵌出界面优化需求）。展示位置：嵌出页首页中部品牌图区。前端上传图片后拿到 URL 再传给后端，后端仅做持久化，不校验图片内容。空串=未设置首页图片。</p>
    */
    @SerializedName("HomepageImage")
    @Expose
    private String HomepageImage;

    /**
    * <p>嵌出页首页欢迎语（可选；华莱士嵌出界面优化需求）。展示位置：嵌出页首页顶部标题下方。建议 ≤ 30 字，空串=首页不展示欢迎语。</p>
    */
    @SerializedName("WelcomeMessage")
    @Expose
    private String WelcomeMessage;

    /**
    * <p>用户头像（只接受cos白名单cos.wedata3.hos以及随机头像CDN：cloudcache.tencent-cloud.com/qcloud/ui/static/We_Data/*.png）</p>
    */
    @SerializedName("Avatar")
    @Expose
    private String Avatar;

    /**
    * <p>是否在后台准备数据资产（可选，默认 false）：true 时请求内只做参数校验，智能体置为 PREPARING 后立即返回，资源校验、写入和知识库同步在后台完成，前端轮询 GetAnalysisSpace 的 PrepareStatus；不传保持同步行为</p>
    */
    @SerializedName("AsyncPrepare")
    @Expose
    private Boolean AsyncPrepare;

    /**
    * <p>分析报告偏好：TRACEABLE=分析溯源，PRESENTATION=汇报与分享。不传时按当前租户默认规则处理。</p>
    */
    @SerializedName("ReportStyle")
    @Expose
    private String ReportStyle;

    /**
     * Get <p>工作空间 ID。可从当前 DataBuddy 工作空间上下文获取。</p> 
     * @return WorkspaceId <p>工作空间 ID。可从当前 DataBuddy 工作空间上下文获取。</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>工作空间 ID。可从当前 DataBuddy 工作空间上下文获取。</p>
     * @param WorkspaceId <p>工作空间 ID。可从当前 DataBuddy 工作空间上下文获取。</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get <p>分析空间名称（必填；同企业同 workspace 下唯一；1.UTF-8 不超过255字节（大约85个汉字。2.不含含/或\。3.ASCII 控制字符范围（0-31和 127）。4.去掉首尾空格后不能是.或..）</p> 
     * @return Name <p>分析空间名称（必填；同企业同 workspace 下唯一；1.UTF-8 不超过255字节（大约85个汉字。2.不含含/或\。3.ASCII 控制字符范围（0-31和 127）。4.去掉首尾空格后不能是.或..）</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>分析空间名称（必填；同企业同 workspace 下唯一；1.UTF-8 不超过255字节（大约85个汉字。2.不含含/或\。3.ASCII 控制字符范围（0-31和 127）。4.去掉首尾空格后不能是.或..）</p>
     * @param Name <p>分析空间名称（必填；同企业同 workspace 下唯一；1.UTF-8 不超过255字节（大约85个汉字。2.不含含/或\。3.ASCII 控制字符范围（0-31和 127）。4.去掉首尾空格后不能是.或..）</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>分析空间描述（可选）</p> 
     * @return Description <p>分析空间描述（可选）</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>分析空间描述（可选）</p>
     * @param Description <p>分析空间描述（可选）</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>创建时同时绑定的资源列表，可选且不超过 30 条。支持 TABLE=数据表、SEMANTIC_MODEL=指标模型、ENTITY=本体实体、LOGICAL_VIEW=逻辑视图；每项传 ResourceType 和 ResourceId。</p> 
     * @return Resources <p>创建时同时绑定的资源列表，可选且不超过 30 条。支持 TABLE=数据表、SEMANTIC_MODEL=指标模型、ENTITY=本体实体、LOGICAL_VIEW=逻辑视图；每项传 ResourceType 和 ResourceId。</p>
     */
    public AnalysisSpaceResourceItem [] getResources() {
        return this.Resources;
    }

    /**
     * Set <p>创建时同时绑定的资源列表，可选且不超过 30 条。支持 TABLE=数据表、SEMANTIC_MODEL=指标模型、ENTITY=本体实体、LOGICAL_VIEW=逻辑视图；每项传 ResourceType 和 ResourceId。</p>
     * @param Resources <p>创建时同时绑定的资源列表，可选且不超过 30 条。支持 TABLE=数据表、SEMANTIC_MODEL=指标模型、ENTITY=本体实体、LOGICAL_VIEW=逻辑视图；每项传 ResourceType 和 ResourceId。</p>
     */
    public void setResources(AnalysisSpaceResourceItem [] Resources) {
        this.Resources = Resources;
    }

    /**
     * Get <p>示例问题列表（可选；最多 20 条，单条长度不超过 500 字符）</p> 
     * @return ExampleQuestions <p>示例问题列表（可选；最多 20 条，单条长度不超过 500 字符）</p>
     */
    public String [] getExampleQuestions() {
        return this.ExampleQuestions;
    }

    /**
     * Set <p>示例问题列表（可选；最多 20 条，单条长度不超过 500 字符）</p>
     * @param ExampleQuestions <p>示例问题列表（可选；最多 20 条，单条长度不超过 500 字符）</p>
     */
    public void setExampleQuestions(String [] ExampleQuestions) {
        this.ExampleQuestions = ExampleQuestions;
    }

    /**
     * Get <p>分析空间类型，枚举值：1=普通空间（默认），2=临时分析空间（DataBuddy 一次性会话等临时场景）</p> 
     * @return SpaceType <p>分析空间类型，枚举值：1=普通空间（默认），2=临时分析空间（DataBuddy 一次性会话等临时场景）</p>
     */
    public Long getSpaceType() {
        return this.SpaceType;
    }

    /**
     * Set <p>分析空间类型，枚举值：1=普通空间（默认），2=临时分析空间（DataBuddy 一次性会话等临时场景）</p>
     * @param SpaceType <p>分析空间类型，枚举值：1=普通空间（默认），2=临时分析空间（DataBuddy 一次性会话等临时场景）</p>
     */
    public void setSpaceType(Long SpaceType) {
        this.SpaceType = SpaceType;
    }

    /**
     * Get <p>TC资源选择计算资源id（通过listComputeResources接口获取）</p> 
     * @return ComputeResourceId <p>TC资源选择计算资源id（通过listComputeResources接口获取）</p>
     */
    public String getComputeResourceId() {
        return this.ComputeResourceId;
    }

    /**
     * Set <p>TC资源选择计算资源id（通过listComputeResources接口获取）</p>
     * @param ComputeResourceId <p>TC资源选择计算资源id（通过listComputeResources接口获取）</p>
     */
    public void setComputeResourceId(String ComputeResourceId) {
        this.ComputeResourceId = ComputeResourceId;
    }

    /**
     * Get <p>计算资源类型标签（通过listComputeResources接口获取）</p> 
     * @return ClusterType <p>计算资源类型标签（通过listComputeResources接口获取）</p>
     */
    public String getClusterType() {
        return this.ClusterType;
    }

    /**
     * Set <p>计算资源类型标签（通过listComputeResources接口获取）</p>
     * @param ClusterType <p>计算资源类型标签（通过listComputeResources接口获取）</p>
     */
    public void setClusterType(String ClusterType) {
        this.ClusterType = ClusterType;
    }

    /**
     * Get <p>嵌出页首页图片 URL（可选；华莱士嵌出界面优化需求）。展示位置：嵌出页首页中部品牌图区。前端上传图片后拿到 URL 再传给后端，后端仅做持久化，不校验图片内容。空串=未设置首页图片。</p> 
     * @return HomepageImage <p>嵌出页首页图片 URL（可选；华莱士嵌出界面优化需求）。展示位置：嵌出页首页中部品牌图区。前端上传图片后拿到 URL 再传给后端，后端仅做持久化，不校验图片内容。空串=未设置首页图片。</p>
     */
    public String getHomepageImage() {
        return this.HomepageImage;
    }

    /**
     * Set <p>嵌出页首页图片 URL（可选；华莱士嵌出界面优化需求）。展示位置：嵌出页首页中部品牌图区。前端上传图片后拿到 URL 再传给后端，后端仅做持久化，不校验图片内容。空串=未设置首页图片。</p>
     * @param HomepageImage <p>嵌出页首页图片 URL（可选；华莱士嵌出界面优化需求）。展示位置：嵌出页首页中部品牌图区。前端上传图片后拿到 URL 再传给后端，后端仅做持久化，不校验图片内容。空串=未设置首页图片。</p>
     */
    public void setHomepageImage(String HomepageImage) {
        this.HomepageImage = HomepageImage;
    }

    /**
     * Get <p>嵌出页首页欢迎语（可选；华莱士嵌出界面优化需求）。展示位置：嵌出页首页顶部标题下方。建议 ≤ 30 字，空串=首页不展示欢迎语。</p> 
     * @return WelcomeMessage <p>嵌出页首页欢迎语（可选；华莱士嵌出界面优化需求）。展示位置：嵌出页首页顶部标题下方。建议 ≤ 30 字，空串=首页不展示欢迎语。</p>
     */
    public String getWelcomeMessage() {
        return this.WelcomeMessage;
    }

    /**
     * Set <p>嵌出页首页欢迎语（可选；华莱士嵌出界面优化需求）。展示位置：嵌出页首页顶部标题下方。建议 ≤ 30 字，空串=首页不展示欢迎语。</p>
     * @param WelcomeMessage <p>嵌出页首页欢迎语（可选；华莱士嵌出界面优化需求）。展示位置：嵌出页首页顶部标题下方。建议 ≤ 30 字，空串=首页不展示欢迎语。</p>
     */
    public void setWelcomeMessage(String WelcomeMessage) {
        this.WelcomeMessage = WelcomeMessage;
    }

    /**
     * Get <p>用户头像（只接受cos白名单cos.wedata3.hos以及随机头像CDN：cloudcache.tencent-cloud.com/qcloud/ui/static/We_Data/*.png）</p> 
     * @return Avatar <p>用户头像（只接受cos白名单cos.wedata3.hos以及随机头像CDN：cloudcache.tencent-cloud.com/qcloud/ui/static/We_Data/*.png）</p>
     */
    public String getAvatar() {
        return this.Avatar;
    }

    /**
     * Set <p>用户头像（只接受cos白名单cos.wedata3.hos以及随机头像CDN：cloudcache.tencent-cloud.com/qcloud/ui/static/We_Data/*.png）</p>
     * @param Avatar <p>用户头像（只接受cos白名单cos.wedata3.hos以及随机头像CDN：cloudcache.tencent-cloud.com/qcloud/ui/static/We_Data/*.png）</p>
     */
    public void setAvatar(String Avatar) {
        this.Avatar = Avatar;
    }

    /**
     * Get <p>是否在后台准备数据资产（可选，默认 false）：true 时请求内只做参数校验，智能体置为 PREPARING 后立即返回，资源校验、写入和知识库同步在后台完成，前端轮询 GetAnalysisSpace 的 PrepareStatus；不传保持同步行为</p> 
     * @return AsyncPrepare <p>是否在后台准备数据资产（可选，默认 false）：true 时请求内只做参数校验，智能体置为 PREPARING 后立即返回，资源校验、写入和知识库同步在后台完成，前端轮询 GetAnalysisSpace 的 PrepareStatus；不传保持同步行为</p>
     */
    public Boolean getAsyncPrepare() {
        return this.AsyncPrepare;
    }

    /**
     * Set <p>是否在后台准备数据资产（可选，默认 false）：true 时请求内只做参数校验，智能体置为 PREPARING 后立即返回，资源校验、写入和知识库同步在后台完成，前端轮询 GetAnalysisSpace 的 PrepareStatus；不传保持同步行为</p>
     * @param AsyncPrepare <p>是否在后台准备数据资产（可选，默认 false）：true 时请求内只做参数校验，智能体置为 PREPARING 后立即返回，资源校验、写入和知识库同步在后台完成，前端轮询 GetAnalysisSpace 的 PrepareStatus；不传保持同步行为</p>
     */
    public void setAsyncPrepare(Boolean AsyncPrepare) {
        this.AsyncPrepare = AsyncPrepare;
    }

    /**
     * Get <p>分析报告偏好：TRACEABLE=分析溯源，PRESENTATION=汇报与分享。不传时按当前租户默认规则处理。</p> 
     * @return ReportStyle <p>分析报告偏好：TRACEABLE=分析溯源，PRESENTATION=汇报与分享。不传时按当前租户默认规则处理。</p>
     */
    public String getReportStyle() {
        return this.ReportStyle;
    }

    /**
     * Set <p>分析报告偏好：TRACEABLE=分析溯源，PRESENTATION=汇报与分享。不传时按当前租户默认规则处理。</p>
     * @param ReportStyle <p>分析报告偏好：TRACEABLE=分析溯源，PRESENTATION=汇报与分享。不传时按当前租户默认规则处理。</p>
     */
    public void setReportStyle(String ReportStyle) {
        this.ReportStyle = ReportStyle;
    }

    public CreateAnalysisSpaceRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateAnalysisSpaceRequest(CreateAnalysisSpaceRequest source) {
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.Resources != null) {
            this.Resources = new AnalysisSpaceResourceItem[source.Resources.length];
            for (int i = 0; i < source.Resources.length; i++) {
                this.Resources[i] = new AnalysisSpaceResourceItem(source.Resources[i]);
            }
        }
        if (source.ExampleQuestions != null) {
            this.ExampleQuestions = new String[source.ExampleQuestions.length];
            for (int i = 0; i < source.ExampleQuestions.length; i++) {
                this.ExampleQuestions[i] = new String(source.ExampleQuestions[i]);
            }
        }
        if (source.SpaceType != null) {
            this.SpaceType = new Long(source.SpaceType);
        }
        if (source.ComputeResourceId != null) {
            this.ComputeResourceId = new String(source.ComputeResourceId);
        }
        if (source.ClusterType != null) {
            this.ClusterType = new String(source.ClusterType);
        }
        if (source.HomepageImage != null) {
            this.HomepageImage = new String(source.HomepageImage);
        }
        if (source.WelcomeMessage != null) {
            this.WelcomeMessage = new String(source.WelcomeMessage);
        }
        if (source.Avatar != null) {
            this.Avatar = new String(source.Avatar);
        }
        if (source.AsyncPrepare != null) {
            this.AsyncPrepare = new Boolean(source.AsyncPrepare);
        }
        if (source.ReportStyle != null) {
            this.ReportStyle = new String(source.ReportStyle);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamArrayObj(map, prefix + "Resources.", this.Resources);
        this.setParamArraySimple(map, prefix + "ExampleQuestions.", this.ExampleQuestions);
        this.setParamSimple(map, prefix + "SpaceType", this.SpaceType);
        this.setParamSimple(map, prefix + "ComputeResourceId", this.ComputeResourceId);
        this.setParamSimple(map, prefix + "ClusterType", this.ClusterType);
        this.setParamSimple(map, prefix + "HomepageImage", this.HomepageImage);
        this.setParamSimple(map, prefix + "WelcomeMessage", this.WelcomeMessage);
        this.setParamSimple(map, prefix + "Avatar", this.Avatar);
        this.setParamSimple(map, prefix + "AsyncPrepare", this.AsyncPrepare);
        this.setParamSimple(map, prefix + "ReportStyle", this.ReportStyle);

    }
}

