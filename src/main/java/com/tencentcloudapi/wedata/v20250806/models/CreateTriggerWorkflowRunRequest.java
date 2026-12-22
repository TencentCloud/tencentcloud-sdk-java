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
package com.tencentcloudapi.wedata.v20250806.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateTriggerWorkflowRunRequest extends AbstractModel {

    /**
    * <p>项目ID</p>
    */
    @SerializedName("ProjectId")
    @Expose
    private String ProjectId;

    /**
    * <p>工作流ID</p>
    */
    @SerializedName("WorkflowId")
    @Expose
    private String WorkflowId;

    /**
    * <p>自定义运行参数，如果为空或者null则使用工作流最新配置</p>
    */
    @SerializedName("AdvancedParams")
    @Expose
    private SchedulingParameter [] AdvancedParams;

    /**
    * <p>本次需要运行指定的任务ID集合，如果为null或为空则运行全部</p>
    */
    @SerializedName("TaskIds")
    @Expose
    private String [] TaskIds;

    /**
    * <p>指定的调度资源组id，为空默认原资源组</p>
    */
    @SerializedName("SchedulingResourceGroupId")
    @Expose
    private String SchedulingResourceGroupId;

    /**
    * <p>指定的集成资源组id，为空默认原资源组</p>
    */
    @SerializedName("IntegrationResourceGroupId")
    @Expose
    private String IntegrationResourceGroupId;

    /**
    * <p>运行类型</p><p>枚举值：</p><ul><li>1： 普通运行</li><li>2： 高级运行</li><li>3： 重新启动持续运行的工作流</li></ul><p>普通运行和高级运行无需传入，系统根据 AdvancedParams 是否传入自动推断。重新启动(3)必须显式传入</p>
    */
    @SerializedName("ExecuteType")
    @Expose
    private Long ExecuteType;

    /**
     * Get <p>项目ID</p> 
     * @return ProjectId <p>项目ID</p>
     */
    public String getProjectId() {
        return this.ProjectId;
    }

    /**
     * Set <p>项目ID</p>
     * @param ProjectId <p>项目ID</p>
     */
    public void setProjectId(String ProjectId) {
        this.ProjectId = ProjectId;
    }

    /**
     * Get <p>工作流ID</p> 
     * @return WorkflowId <p>工作流ID</p>
     */
    public String getWorkflowId() {
        return this.WorkflowId;
    }

    /**
     * Set <p>工作流ID</p>
     * @param WorkflowId <p>工作流ID</p>
     */
    public void setWorkflowId(String WorkflowId) {
        this.WorkflowId = WorkflowId;
    }

    /**
     * Get <p>自定义运行参数，如果为空或者null则使用工作流最新配置</p> 
     * @return AdvancedParams <p>自定义运行参数，如果为空或者null则使用工作流最新配置</p>
     */
    public SchedulingParameter [] getAdvancedParams() {
        return this.AdvancedParams;
    }

    /**
     * Set <p>自定义运行参数，如果为空或者null则使用工作流最新配置</p>
     * @param AdvancedParams <p>自定义运行参数，如果为空或者null则使用工作流最新配置</p>
     */
    public void setAdvancedParams(SchedulingParameter [] AdvancedParams) {
        this.AdvancedParams = AdvancedParams;
    }

    /**
     * Get <p>本次需要运行指定的任务ID集合，如果为null或为空则运行全部</p> 
     * @return TaskIds <p>本次需要运行指定的任务ID集合，如果为null或为空则运行全部</p>
     */
    public String [] getTaskIds() {
        return this.TaskIds;
    }

    /**
     * Set <p>本次需要运行指定的任务ID集合，如果为null或为空则运行全部</p>
     * @param TaskIds <p>本次需要运行指定的任务ID集合，如果为null或为空则运行全部</p>
     */
    public void setTaskIds(String [] TaskIds) {
        this.TaskIds = TaskIds;
    }

    /**
     * Get <p>指定的调度资源组id，为空默认原资源组</p> 
     * @return SchedulingResourceGroupId <p>指定的调度资源组id，为空默认原资源组</p>
     */
    public String getSchedulingResourceGroupId() {
        return this.SchedulingResourceGroupId;
    }

    /**
     * Set <p>指定的调度资源组id，为空默认原资源组</p>
     * @param SchedulingResourceGroupId <p>指定的调度资源组id，为空默认原资源组</p>
     */
    public void setSchedulingResourceGroupId(String SchedulingResourceGroupId) {
        this.SchedulingResourceGroupId = SchedulingResourceGroupId;
    }

    /**
     * Get <p>指定的集成资源组id，为空默认原资源组</p> 
     * @return IntegrationResourceGroupId <p>指定的集成资源组id，为空默认原资源组</p>
     */
    public String getIntegrationResourceGroupId() {
        return this.IntegrationResourceGroupId;
    }

    /**
     * Set <p>指定的集成资源组id，为空默认原资源组</p>
     * @param IntegrationResourceGroupId <p>指定的集成资源组id，为空默认原资源组</p>
     */
    public void setIntegrationResourceGroupId(String IntegrationResourceGroupId) {
        this.IntegrationResourceGroupId = IntegrationResourceGroupId;
    }

    /**
     * Get <p>运行类型</p><p>枚举值：</p><ul><li>1： 普通运行</li><li>2： 高级运行</li><li>3： 重新启动持续运行的工作流</li></ul><p>普通运行和高级运行无需传入，系统根据 AdvancedParams 是否传入自动推断。重新启动(3)必须显式传入</p> 
     * @return ExecuteType <p>运行类型</p><p>枚举值：</p><ul><li>1： 普通运行</li><li>2： 高级运行</li><li>3： 重新启动持续运行的工作流</li></ul><p>普通运行和高级运行无需传入，系统根据 AdvancedParams 是否传入自动推断。重新启动(3)必须显式传入</p>
     */
    public Long getExecuteType() {
        return this.ExecuteType;
    }

    /**
     * Set <p>运行类型</p><p>枚举值：</p><ul><li>1： 普通运行</li><li>2： 高级运行</li><li>3： 重新启动持续运行的工作流</li></ul><p>普通运行和高级运行无需传入，系统根据 AdvancedParams 是否传入自动推断。重新启动(3)必须显式传入</p>
     * @param ExecuteType <p>运行类型</p><p>枚举值：</p><ul><li>1： 普通运行</li><li>2： 高级运行</li><li>3： 重新启动持续运行的工作流</li></ul><p>普通运行和高级运行无需传入，系统根据 AdvancedParams 是否传入自动推断。重新启动(3)必须显式传入</p>
     */
    public void setExecuteType(Long ExecuteType) {
        this.ExecuteType = ExecuteType;
    }

    public CreateTriggerWorkflowRunRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateTriggerWorkflowRunRequest(CreateTriggerWorkflowRunRequest source) {
        if (source.ProjectId != null) {
            this.ProjectId = new String(source.ProjectId);
        }
        if (source.WorkflowId != null) {
            this.WorkflowId = new String(source.WorkflowId);
        }
        if (source.AdvancedParams != null) {
            this.AdvancedParams = new SchedulingParameter[source.AdvancedParams.length];
            for (int i = 0; i < source.AdvancedParams.length; i++) {
                this.AdvancedParams[i] = new SchedulingParameter(source.AdvancedParams[i]);
            }
        }
        if (source.TaskIds != null) {
            this.TaskIds = new String[source.TaskIds.length];
            for (int i = 0; i < source.TaskIds.length; i++) {
                this.TaskIds[i] = new String(source.TaskIds[i]);
            }
        }
        if (source.SchedulingResourceGroupId != null) {
            this.SchedulingResourceGroupId = new String(source.SchedulingResourceGroupId);
        }
        if (source.IntegrationResourceGroupId != null) {
            this.IntegrationResourceGroupId = new String(source.IntegrationResourceGroupId);
        }
        if (source.ExecuteType != null) {
            this.ExecuteType = new Long(source.ExecuteType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ProjectId", this.ProjectId);
        this.setParamSimple(map, prefix + "WorkflowId", this.WorkflowId);
        this.setParamArrayObj(map, prefix + "AdvancedParams.", this.AdvancedParams);
        this.setParamArraySimple(map, prefix + "TaskIds.", this.TaskIds);
        this.setParamSimple(map, prefix + "SchedulingResourceGroupId", this.SchedulingResourceGroupId);
        this.setParamSimple(map, prefix + "IntegrationResourceGroupId", this.IntegrationResourceGroupId);
        this.setParamSimple(map, prefix + "ExecuteType", this.ExecuteType);

    }
}

