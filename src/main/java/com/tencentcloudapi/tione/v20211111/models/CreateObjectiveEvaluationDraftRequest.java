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
package com.tencentcloudapi.tione.v20211111.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateObjectiveEvaluationDraftRequest extends AbstractModel {

    /**
    * <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
    */
    @SerializedName("TiProjectId")
    @Expose
    private String TiProjectId;

    /**
    * 任务ID（如果是基于已创建的草稿进行编辑，保存时需要填写TaskId）
    */
    @SerializedName("TaskId")
    @Expose
    private String TaskId;

    /**
    * 用户创建草稿时需要提供名称，以重名校验
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * 草稿内容，完全由前端解析、控制的字符串，后端不作修改
    */
    @SerializedName("Content")
    @Expose
    private String Content;

    /**
    * 标签
    */
    @SerializedName("Tags")
    @Expose
    private Tag [] Tags;

    /**
     * Get <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p> 
     * @return TiProjectId <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     */
    public String getTiProjectId() {
        return this.TiProjectId;
    }

    /**
     * Set <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     * @param TiProjectId <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     */
    public void setTiProjectId(String TiProjectId) {
        this.TiProjectId = TiProjectId;
    }

    /**
     * Get 任务ID（如果是基于已创建的草稿进行编辑，保存时需要填写TaskId） 
     * @return TaskId 任务ID（如果是基于已创建的草稿进行编辑，保存时需要填写TaskId）
     */
    public String getTaskId() {
        return this.TaskId;
    }

    /**
     * Set 任务ID（如果是基于已创建的草稿进行编辑，保存时需要填写TaskId）
     * @param TaskId 任务ID（如果是基于已创建的草稿进行编辑，保存时需要填写TaskId）
     */
    public void setTaskId(String TaskId) {
        this.TaskId = TaskId;
    }

    /**
     * Get 用户创建草稿时需要提供名称，以重名校验 
     * @return Name 用户创建草稿时需要提供名称，以重名校验
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set 用户创建草稿时需要提供名称，以重名校验
     * @param Name 用户创建草稿时需要提供名称，以重名校验
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get 草稿内容，完全由前端解析、控制的字符串，后端不作修改 
     * @return Content 草稿内容，完全由前端解析、控制的字符串，后端不作修改
     */
    public String getContent() {
        return this.Content;
    }

    /**
     * Set 草稿内容，完全由前端解析、控制的字符串，后端不作修改
     * @param Content 草稿内容，完全由前端解析、控制的字符串，后端不作修改
     */
    public void setContent(String Content) {
        this.Content = Content;
    }

    /**
     * Get 标签 
     * @return Tags 标签
     */
    public Tag [] getTags() {
        return this.Tags;
    }

    /**
     * Set 标签
     * @param Tags 标签
     */
    public void setTags(Tag [] Tags) {
        this.Tags = Tags;
    }

    public CreateObjectiveEvaluationDraftRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateObjectiveEvaluationDraftRequest(CreateObjectiveEvaluationDraftRequest source) {
        if (source.TiProjectId != null) {
            this.TiProjectId = new String(source.TiProjectId);
        }
        if (source.TaskId != null) {
            this.TaskId = new String(source.TaskId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Content != null) {
            this.Content = new String(source.Content);
        }
        if (source.Tags != null) {
            this.Tags = new Tag[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new Tag(source.Tags[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TiProjectId", this.TiProjectId);
        this.setParamSimple(map, prefix + "TaskId", this.TaskId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Content", this.Content);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);

    }
}

