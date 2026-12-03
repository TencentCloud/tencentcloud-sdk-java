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

public class ListEntityPermissionScopesRequest extends AbstractModel {

    /**
    * <p>实体类型</p><p>枚举值：</p><ul><li>WORKFLOW： 工作流</li><li>FOLDER： 文件夹</li><li>FILE： 文件</li><li>DASHBOARD： 仪表盘</li><li>COMPUTE_RESOURCE： 计算资源</li><li>NOTEBOOK_FILE： Notebook</li><li>SQL_FILE： SQL</li><li>JOB： 离线接入</li><li>CONNECTION： 数据连接</li><li>SCIENCE_EXPERIENCE： 模型实验</li><li>SCIENCE_ML_SERVER： 模型服务</li><li>CHAT_BI： 智能分析空间</li><li>STREAM_TASK： 实时接入</li><li>METRIC： 指标</li><li>AGENT： 智能体</li><li>DATABUDDY_BUSINESS_SPACE： Databuddy业务空间</li><li>SEMANTIC_MODEL： 语义模型</li><li>KNOWLEDGE_BASE： 知识库</li></ul>
    */
    @SerializedName("EntityType")
    @Expose
    private String EntityType;

    /**
    * <p>工作空间ID(建议传)</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
     * Get <p>实体类型</p><p>枚举值：</p><ul><li>WORKFLOW： 工作流</li><li>FOLDER： 文件夹</li><li>FILE： 文件</li><li>DASHBOARD： 仪表盘</li><li>COMPUTE_RESOURCE： 计算资源</li><li>NOTEBOOK_FILE： Notebook</li><li>SQL_FILE： SQL</li><li>JOB： 离线接入</li><li>CONNECTION： 数据连接</li><li>SCIENCE_EXPERIENCE： 模型实验</li><li>SCIENCE_ML_SERVER： 模型服务</li><li>CHAT_BI： 智能分析空间</li><li>STREAM_TASK： 实时接入</li><li>METRIC： 指标</li><li>AGENT： 智能体</li><li>DATABUDDY_BUSINESS_SPACE： Databuddy业务空间</li><li>SEMANTIC_MODEL： 语义模型</li><li>KNOWLEDGE_BASE： 知识库</li></ul> 
     * @return EntityType <p>实体类型</p><p>枚举值：</p><ul><li>WORKFLOW： 工作流</li><li>FOLDER： 文件夹</li><li>FILE： 文件</li><li>DASHBOARD： 仪表盘</li><li>COMPUTE_RESOURCE： 计算资源</li><li>NOTEBOOK_FILE： Notebook</li><li>SQL_FILE： SQL</li><li>JOB： 离线接入</li><li>CONNECTION： 数据连接</li><li>SCIENCE_EXPERIENCE： 模型实验</li><li>SCIENCE_ML_SERVER： 模型服务</li><li>CHAT_BI： 智能分析空间</li><li>STREAM_TASK： 实时接入</li><li>METRIC： 指标</li><li>AGENT： 智能体</li><li>DATABUDDY_BUSINESS_SPACE： Databuddy业务空间</li><li>SEMANTIC_MODEL： 语义模型</li><li>KNOWLEDGE_BASE： 知识库</li></ul>
     */
    public String getEntityType() {
        return this.EntityType;
    }

    /**
     * Set <p>实体类型</p><p>枚举值：</p><ul><li>WORKFLOW： 工作流</li><li>FOLDER： 文件夹</li><li>FILE： 文件</li><li>DASHBOARD： 仪表盘</li><li>COMPUTE_RESOURCE： 计算资源</li><li>NOTEBOOK_FILE： Notebook</li><li>SQL_FILE： SQL</li><li>JOB： 离线接入</li><li>CONNECTION： 数据连接</li><li>SCIENCE_EXPERIENCE： 模型实验</li><li>SCIENCE_ML_SERVER： 模型服务</li><li>CHAT_BI： 智能分析空间</li><li>STREAM_TASK： 实时接入</li><li>METRIC： 指标</li><li>AGENT： 智能体</li><li>DATABUDDY_BUSINESS_SPACE： Databuddy业务空间</li><li>SEMANTIC_MODEL： 语义模型</li><li>KNOWLEDGE_BASE： 知识库</li></ul>
     * @param EntityType <p>实体类型</p><p>枚举值：</p><ul><li>WORKFLOW： 工作流</li><li>FOLDER： 文件夹</li><li>FILE： 文件</li><li>DASHBOARD： 仪表盘</li><li>COMPUTE_RESOURCE： 计算资源</li><li>NOTEBOOK_FILE： Notebook</li><li>SQL_FILE： SQL</li><li>JOB： 离线接入</li><li>CONNECTION： 数据连接</li><li>SCIENCE_EXPERIENCE： 模型实验</li><li>SCIENCE_ML_SERVER： 模型服务</li><li>CHAT_BI： 智能分析空间</li><li>STREAM_TASK： 实时接入</li><li>METRIC： 指标</li><li>AGENT： 智能体</li><li>DATABUDDY_BUSINESS_SPACE： Databuddy业务空间</li><li>SEMANTIC_MODEL： 语义模型</li><li>KNOWLEDGE_BASE： 知识库</li></ul>
     */
    public void setEntityType(String EntityType) {
        this.EntityType = EntityType;
    }

    /**
     * Get <p>工作空间ID(建议传)</p> 
     * @return WorkspaceId <p>工作空间ID(建议传)</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>工作空间ID(建议传)</p>
     * @param WorkspaceId <p>工作空间ID(建议传)</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    public ListEntityPermissionScopesRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ListEntityPermissionScopesRequest(ListEntityPermissionScopesRequest source) {
        if (source.EntityType != null) {
            this.EntityType = new String(source.EntityType);
        }
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "EntityType", this.EntityType);
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);

    }
}

