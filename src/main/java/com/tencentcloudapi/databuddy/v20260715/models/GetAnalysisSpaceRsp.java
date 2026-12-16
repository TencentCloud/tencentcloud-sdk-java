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

public class GetAnalysisSpaceRsp extends AbstractModel {

    /**
    * <p>分析空间唯一标识。由 CreateAnalysisSpace 创建成功后返回；也可从 ListAnalysisSpaces 列表项或 GetAnalysisSpace 返回值获取。</p>
    */
    @SerializedName("AnalysisSpaceId")
    @Expose
    private String AnalysisSpaceId;

    /**
    * <p>分析空间名称</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>分析空间描述（可能为空串）</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>创建人 UIN</p>
    */
    @SerializedName("CreateUserUin")
    @Expose
    private String CreateUserUin;

    /**
    * <p>创建时间，毫秒级 Unix 时间戳（如 1784616382163）</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>最近修改人 UIN</p>
    */
    @SerializedName("UpdateUserUin")
    @Expose
    private String UpdateUserUin;

    /**
    * <p>最近修改时间，毫秒级 Unix 时间戳（如 1784616382163）</p>
    */
    @SerializedName("ModifyTime")
    @Expose
    private String ModifyTime;

    /**
    * <p>示例问题列表（无示例问题时为空数组 []）</p>
    */
    @SerializedName("ExampleQuestions")
    @Expose
    private String [] ExampleQuestions;

    /**
    * <p>当前用户对该分析空间的权限信息（仅供 UI 展示，非鉴权依据）。权限服务异常时为 null，前端应按最小权限兜底</p>
    */
    @SerializedName("PermissionInfo")
    @Expose
    private AnalysisSpacePermissionInfo PermissionInfo;

    /**
    * <p>绑定的私有知识库 ID（只要分析空间存在，此字段一定非空）</p>
    */
    @SerializedName("KbId")
    @Expose
    private String KbId;

    /**
    * <p>分析空间类型，枚举值：1=普通空间（默认），2=临时分析空间（DataBuddy 一次性会话等临时场景）</p>
    */
    @SerializedName("SpaceType")
    @Expose
    private Long SpaceType;

    /**
    * <p>计算资源id</p>
    */
    @SerializedName("ComputeResourceId")
    @Expose
    private String ComputeResourceId;

    /**
    * <p>计算资源id类型（SPARK/DORIS）</p>
    */
    @SerializedName("ClusterType")
    @Expose
    private String ClusterType;

    /**
    * <p>嵌出页首页图片 URL（华莱士嵌出界面优化需求）；空串表示未设置。DB 直读，展示在嵌出页首页中部品牌图区。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("HomepageImage")
    @Expose
    private String HomepageImage;

    /**
    * <p>嵌出页首页欢迎语（华莱士嵌出界面优化需求）；空串表示未设置（首页不展示）。DB 直读，展示在嵌出页首页顶部标题下方；建议 ≤ 30 字。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("WelcomeMessage")
    @Expose
    private String WelcomeMessage;

    /**
    * <p>sql是否展示（1-展示，0-不展示），默认1</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ShowSql")
    @Expose
    private Long ShowSql;

    /**
    * <p>负责人名称</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("OwnerName")
    @Expose
    private String OwnerName;

    /**
    * <p>用户头像</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Avatar")
    @Expose
    private String Avatar;

    /**
    * 健康度汇总（2026-11）；HealthStatus=UNCHECKED 表示从未成功检查过或结果已过期。
    */
    @SerializedName("Health")
    @Expose
    private AnalysisAgentHealth Health;

    /**
    * <p>数据资产准备状态：READY（就绪）/ PREPARING（准备中，不能对话、不能再次编辑资源）/ FAILED（准备失败，资源已回滚到提交前）</p>
    */
    @SerializedName("PrepareStatus")
    @Expose
    private String PrepareStatus;

    /**
    * <p>最近一次准备失败的原因，仅 FAILED 时有值</p>
    */
    @SerializedName("PrepareError")
    @Expose
    private String PrepareError;

    /**
    * <p>分析报告偏好：TRACEABLE=分析溯源，PRESENTATION=汇报与分享。</p>
    */
    @SerializedName("ReportStyle")
    @Expose
    private String ReportStyle;

    /**
     * Get <p>分析空间唯一标识。由 CreateAnalysisSpace 创建成功后返回；也可从 ListAnalysisSpaces 列表项或 GetAnalysisSpace 返回值获取。</p> 
     * @return AnalysisSpaceId <p>分析空间唯一标识。由 CreateAnalysisSpace 创建成功后返回；也可从 ListAnalysisSpaces 列表项或 GetAnalysisSpace 返回值获取。</p>
     */
    public String getAnalysisSpaceId() {
        return this.AnalysisSpaceId;
    }

    /**
     * Set <p>分析空间唯一标识。由 CreateAnalysisSpace 创建成功后返回；也可从 ListAnalysisSpaces 列表项或 GetAnalysisSpace 返回值获取。</p>
     * @param AnalysisSpaceId <p>分析空间唯一标识。由 CreateAnalysisSpace 创建成功后返回；也可从 ListAnalysisSpaces 列表项或 GetAnalysisSpace 返回值获取。</p>
     */
    public void setAnalysisSpaceId(String AnalysisSpaceId) {
        this.AnalysisSpaceId = AnalysisSpaceId;
    }

    /**
     * Get <p>分析空间名称</p> 
     * @return Name <p>分析空间名称</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>分析空间名称</p>
     * @param Name <p>分析空间名称</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>分析空间描述（可能为空串）</p> 
     * @return Description <p>分析空间描述（可能为空串）</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>分析空间描述（可能为空串）</p>
     * @param Description <p>分析空间描述（可能为空串）</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>创建人 UIN</p> 
     * @return CreateUserUin <p>创建人 UIN</p>
     */
    public String getCreateUserUin() {
        return this.CreateUserUin;
    }

    /**
     * Set <p>创建人 UIN</p>
     * @param CreateUserUin <p>创建人 UIN</p>
     */
    public void setCreateUserUin(String CreateUserUin) {
        this.CreateUserUin = CreateUserUin;
    }

    /**
     * Get <p>创建时间，毫秒级 Unix 时间戳（如 1784616382163）</p> 
     * @return CreateTime <p>创建时间，毫秒级 Unix 时间戳（如 1784616382163）</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>创建时间，毫秒级 Unix 时间戳（如 1784616382163）</p>
     * @param CreateTime <p>创建时间，毫秒级 Unix 时间戳（如 1784616382163）</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>最近修改人 UIN</p> 
     * @return UpdateUserUin <p>最近修改人 UIN</p>
     */
    public String getUpdateUserUin() {
        return this.UpdateUserUin;
    }

    /**
     * Set <p>最近修改人 UIN</p>
     * @param UpdateUserUin <p>最近修改人 UIN</p>
     */
    public void setUpdateUserUin(String UpdateUserUin) {
        this.UpdateUserUin = UpdateUserUin;
    }

    /**
     * Get <p>最近修改时间，毫秒级 Unix 时间戳（如 1784616382163）</p> 
     * @return ModifyTime <p>最近修改时间，毫秒级 Unix 时间戳（如 1784616382163）</p>
     */
    public String getModifyTime() {
        return this.ModifyTime;
    }

    /**
     * Set <p>最近修改时间，毫秒级 Unix 时间戳（如 1784616382163）</p>
     * @param ModifyTime <p>最近修改时间，毫秒级 Unix 时间戳（如 1784616382163）</p>
     */
    public void setModifyTime(String ModifyTime) {
        this.ModifyTime = ModifyTime;
    }

    /**
     * Get <p>示例问题列表（无示例问题时为空数组 []）</p> 
     * @return ExampleQuestions <p>示例问题列表（无示例问题时为空数组 []）</p>
     */
    public String [] getExampleQuestions() {
        return this.ExampleQuestions;
    }

    /**
     * Set <p>示例问题列表（无示例问题时为空数组 []）</p>
     * @param ExampleQuestions <p>示例问题列表（无示例问题时为空数组 []）</p>
     */
    public void setExampleQuestions(String [] ExampleQuestions) {
        this.ExampleQuestions = ExampleQuestions;
    }

    /**
     * Get <p>当前用户对该分析空间的权限信息（仅供 UI 展示，非鉴权依据）。权限服务异常时为 null，前端应按最小权限兜底</p> 
     * @return PermissionInfo <p>当前用户对该分析空间的权限信息（仅供 UI 展示，非鉴权依据）。权限服务异常时为 null，前端应按最小权限兜底</p>
     */
    public AnalysisSpacePermissionInfo getPermissionInfo() {
        return this.PermissionInfo;
    }

    /**
     * Set <p>当前用户对该分析空间的权限信息（仅供 UI 展示，非鉴权依据）。权限服务异常时为 null，前端应按最小权限兜底</p>
     * @param PermissionInfo <p>当前用户对该分析空间的权限信息（仅供 UI 展示，非鉴权依据）。权限服务异常时为 null，前端应按最小权限兜底</p>
     */
    public void setPermissionInfo(AnalysisSpacePermissionInfo PermissionInfo) {
        this.PermissionInfo = PermissionInfo;
    }

    /**
     * Get <p>绑定的私有知识库 ID（只要分析空间存在，此字段一定非空）</p> 
     * @return KbId <p>绑定的私有知识库 ID（只要分析空间存在，此字段一定非空）</p>
     */
    public String getKbId() {
        return this.KbId;
    }

    /**
     * Set <p>绑定的私有知识库 ID（只要分析空间存在，此字段一定非空）</p>
     * @param KbId <p>绑定的私有知识库 ID（只要分析空间存在，此字段一定非空）</p>
     */
    public void setKbId(String KbId) {
        this.KbId = KbId;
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
     * Get <p>计算资源id</p> 
     * @return ComputeResourceId <p>计算资源id</p>
     */
    public String getComputeResourceId() {
        return this.ComputeResourceId;
    }

    /**
     * Set <p>计算资源id</p>
     * @param ComputeResourceId <p>计算资源id</p>
     */
    public void setComputeResourceId(String ComputeResourceId) {
        this.ComputeResourceId = ComputeResourceId;
    }

    /**
     * Get <p>计算资源id类型（SPARK/DORIS）</p> 
     * @return ClusterType <p>计算资源id类型（SPARK/DORIS）</p>
     */
    public String getClusterType() {
        return this.ClusterType;
    }

    /**
     * Set <p>计算资源id类型（SPARK/DORIS）</p>
     * @param ClusterType <p>计算资源id类型（SPARK/DORIS）</p>
     */
    public void setClusterType(String ClusterType) {
        this.ClusterType = ClusterType;
    }

    /**
     * Get <p>嵌出页首页图片 URL（华莱士嵌出界面优化需求）；空串表示未设置。DB 直读，展示在嵌出页首页中部品牌图区。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return HomepageImage <p>嵌出页首页图片 URL（华莱士嵌出界面优化需求）；空串表示未设置。DB 直读，展示在嵌出页首页中部品牌图区。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getHomepageImage() {
        return this.HomepageImage;
    }

    /**
     * Set <p>嵌出页首页图片 URL（华莱士嵌出界面优化需求）；空串表示未设置。DB 直读，展示在嵌出页首页中部品牌图区。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param HomepageImage <p>嵌出页首页图片 URL（华莱士嵌出界面优化需求）；空串表示未设置。DB 直读，展示在嵌出页首页中部品牌图区。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setHomepageImage(String HomepageImage) {
        this.HomepageImage = HomepageImage;
    }

    /**
     * Get <p>嵌出页首页欢迎语（华莱士嵌出界面优化需求）；空串表示未设置（首页不展示）。DB 直读，展示在嵌出页首页顶部标题下方；建议 ≤ 30 字。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return WelcomeMessage <p>嵌出页首页欢迎语（华莱士嵌出界面优化需求）；空串表示未设置（首页不展示）。DB 直读，展示在嵌出页首页顶部标题下方；建议 ≤ 30 字。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getWelcomeMessage() {
        return this.WelcomeMessage;
    }

    /**
     * Set <p>嵌出页首页欢迎语（华莱士嵌出界面优化需求）；空串表示未设置（首页不展示）。DB 直读，展示在嵌出页首页顶部标题下方；建议 ≤ 30 字。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param WelcomeMessage <p>嵌出页首页欢迎语（华莱士嵌出界面优化需求）；空串表示未设置（首页不展示）。DB 直读，展示在嵌出页首页顶部标题下方；建议 ≤ 30 字。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setWelcomeMessage(String WelcomeMessage) {
        this.WelcomeMessage = WelcomeMessage;
    }

    /**
     * Get <p>sql是否展示（1-展示，0-不展示），默认1</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ShowSql <p>sql是否展示（1-展示，0-不展示），默认1</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getShowSql() {
        return this.ShowSql;
    }

    /**
     * Set <p>sql是否展示（1-展示，0-不展示），默认1</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ShowSql <p>sql是否展示（1-展示，0-不展示），默认1</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setShowSql(Long ShowSql) {
        this.ShowSql = ShowSql;
    }

    /**
     * Get <p>负责人名称</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return OwnerName <p>负责人名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getOwnerName() {
        return this.OwnerName;
    }

    /**
     * Set <p>负责人名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param OwnerName <p>负责人名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setOwnerName(String OwnerName) {
        this.OwnerName = OwnerName;
    }

    /**
     * Get <p>用户头像</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Avatar <p>用户头像</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getAvatar() {
        return this.Avatar;
    }

    /**
     * Set <p>用户头像</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Avatar <p>用户头像</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAvatar(String Avatar) {
        this.Avatar = Avatar;
    }

    /**
     * Get 健康度汇总（2026-11）；HealthStatus=UNCHECKED 表示从未成功检查过或结果已过期。 
     * @return Health 健康度汇总（2026-11）；HealthStatus=UNCHECKED 表示从未成功检查过或结果已过期。
     */
    public AnalysisAgentHealth getHealth() {
        return this.Health;
    }

    /**
     * Set 健康度汇总（2026-11）；HealthStatus=UNCHECKED 表示从未成功检查过或结果已过期。
     * @param Health 健康度汇总（2026-11）；HealthStatus=UNCHECKED 表示从未成功检查过或结果已过期。
     */
    public void setHealth(AnalysisAgentHealth Health) {
        this.Health = Health;
    }

    /**
     * Get <p>数据资产准备状态：READY（就绪）/ PREPARING（准备中，不能对话、不能再次编辑资源）/ FAILED（准备失败，资源已回滚到提交前）</p> 
     * @return PrepareStatus <p>数据资产准备状态：READY（就绪）/ PREPARING（准备中，不能对话、不能再次编辑资源）/ FAILED（准备失败，资源已回滚到提交前）</p>
     */
    public String getPrepareStatus() {
        return this.PrepareStatus;
    }

    /**
     * Set <p>数据资产准备状态：READY（就绪）/ PREPARING（准备中，不能对话、不能再次编辑资源）/ FAILED（准备失败，资源已回滚到提交前）</p>
     * @param PrepareStatus <p>数据资产准备状态：READY（就绪）/ PREPARING（准备中，不能对话、不能再次编辑资源）/ FAILED（准备失败，资源已回滚到提交前）</p>
     */
    public void setPrepareStatus(String PrepareStatus) {
        this.PrepareStatus = PrepareStatus;
    }

    /**
     * Get <p>最近一次准备失败的原因，仅 FAILED 时有值</p> 
     * @return PrepareError <p>最近一次准备失败的原因，仅 FAILED 时有值</p>
     */
    public String getPrepareError() {
        return this.PrepareError;
    }

    /**
     * Set <p>最近一次准备失败的原因，仅 FAILED 时有值</p>
     * @param PrepareError <p>最近一次准备失败的原因，仅 FAILED 时有值</p>
     */
    public void setPrepareError(String PrepareError) {
        this.PrepareError = PrepareError;
    }

    /**
     * Get <p>分析报告偏好：TRACEABLE=分析溯源，PRESENTATION=汇报与分享。</p> 
     * @return ReportStyle <p>分析报告偏好：TRACEABLE=分析溯源，PRESENTATION=汇报与分享。</p>
     */
    public String getReportStyle() {
        return this.ReportStyle;
    }

    /**
     * Set <p>分析报告偏好：TRACEABLE=分析溯源，PRESENTATION=汇报与分享。</p>
     * @param ReportStyle <p>分析报告偏好：TRACEABLE=分析溯源，PRESENTATION=汇报与分享。</p>
     */
    public void setReportStyle(String ReportStyle) {
        this.ReportStyle = ReportStyle;
    }

    public GetAnalysisSpaceRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public GetAnalysisSpaceRsp(GetAnalysisSpaceRsp source) {
        if (source.AnalysisSpaceId != null) {
            this.AnalysisSpaceId = new String(source.AnalysisSpaceId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.CreateUserUin != null) {
            this.CreateUserUin = new String(source.CreateUserUin);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.UpdateUserUin != null) {
            this.UpdateUserUin = new String(source.UpdateUserUin);
        }
        if (source.ModifyTime != null) {
            this.ModifyTime = new String(source.ModifyTime);
        }
        if (source.ExampleQuestions != null) {
            this.ExampleQuestions = new String[source.ExampleQuestions.length];
            for (int i = 0; i < source.ExampleQuestions.length; i++) {
                this.ExampleQuestions[i] = new String(source.ExampleQuestions[i]);
            }
        }
        if (source.PermissionInfo != null) {
            this.PermissionInfo = new AnalysisSpacePermissionInfo(source.PermissionInfo);
        }
        if (source.KbId != null) {
            this.KbId = new String(source.KbId);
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
        if (source.ShowSql != null) {
            this.ShowSql = new Long(source.ShowSql);
        }
        if (source.OwnerName != null) {
            this.OwnerName = new String(source.OwnerName);
        }
        if (source.Avatar != null) {
            this.Avatar = new String(source.Avatar);
        }
        if (source.Health != null) {
            this.Health = new AnalysisAgentHealth(source.Health);
        }
        if (source.PrepareStatus != null) {
            this.PrepareStatus = new String(source.PrepareStatus);
        }
        if (source.PrepareError != null) {
            this.PrepareError = new String(source.PrepareError);
        }
        if (source.ReportStyle != null) {
            this.ReportStyle = new String(source.ReportStyle);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AnalysisSpaceId", this.AnalysisSpaceId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "CreateUserUin", this.CreateUserUin);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "UpdateUserUin", this.UpdateUserUin);
        this.setParamSimple(map, prefix + "ModifyTime", this.ModifyTime);
        this.setParamArraySimple(map, prefix + "ExampleQuestions.", this.ExampleQuestions);
        this.setParamObj(map, prefix + "PermissionInfo.", this.PermissionInfo);
        this.setParamSimple(map, prefix + "KbId", this.KbId);
        this.setParamSimple(map, prefix + "SpaceType", this.SpaceType);
        this.setParamSimple(map, prefix + "ComputeResourceId", this.ComputeResourceId);
        this.setParamSimple(map, prefix + "ClusterType", this.ClusterType);
        this.setParamSimple(map, prefix + "HomepageImage", this.HomepageImage);
        this.setParamSimple(map, prefix + "WelcomeMessage", this.WelcomeMessage);
        this.setParamSimple(map, prefix + "ShowSql", this.ShowSql);
        this.setParamSimple(map, prefix + "OwnerName", this.OwnerName);
        this.setParamSimple(map, prefix + "Avatar", this.Avatar);
        this.setParamObj(map, prefix + "Health.", this.Health);
        this.setParamSimple(map, prefix + "PrepareStatus", this.PrepareStatus);
        this.setParamSimple(map, prefix + "PrepareError", this.PrepareError);
        this.setParamSimple(map, prefix + "ReportStyle", this.ReportStyle);

    }
}

