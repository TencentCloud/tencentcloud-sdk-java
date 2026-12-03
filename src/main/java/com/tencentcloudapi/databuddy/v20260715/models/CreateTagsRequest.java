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

public class CreateTagsRequest extends AbstractModel {

    /**
    * <p>工作空间ID（必填）</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>要创建的标签列表（必填）</p>
    */
    @SerializedName("Tags")
    @Expose
    private CreateTagInfo [] Tags;

    /**
    * <p>请求来源（可选，内部标识，外部调用无需填写）</p>
    */
    @SerializedName("Source")
    @Expose
    private String Source;

    /**
    * <p>是否为租户共享标签（可选，默认false）；true=跨工作空间共享，false=当前工作空间私有</p>
    */
    @SerializedName("Shared")
    @Expose
    private Boolean Shared;

    /**
     * Get <p>工作空间ID（必填）</p> 
     * @return WorkspaceId <p>工作空间ID（必填）</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>工作空间ID（必填）</p>
     * @param WorkspaceId <p>工作空间ID（必填）</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get <p>要创建的标签列表（必填）</p> 
     * @return Tags <p>要创建的标签列表（必填）</p>
     */
    public CreateTagInfo [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>要创建的标签列表（必填）</p>
     * @param Tags <p>要创建的标签列表（必填）</p>
     */
    public void setTags(CreateTagInfo [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get <p>请求来源（可选，内部标识，外部调用无需填写）</p> 
     * @return Source <p>请求来源（可选，内部标识，外部调用无需填写）</p>
     */
    public String getSource() {
        return this.Source;
    }

    /**
     * Set <p>请求来源（可选，内部标识，外部调用无需填写）</p>
     * @param Source <p>请求来源（可选，内部标识，外部调用无需填写）</p>
     */
    public void setSource(String Source) {
        this.Source = Source;
    }

    /**
     * Get <p>是否为租户共享标签（可选，默认false）；true=跨工作空间共享，false=当前工作空间私有</p> 
     * @return Shared <p>是否为租户共享标签（可选，默认false）；true=跨工作空间共享，false=当前工作空间私有</p>
     */
    public Boolean getShared() {
        return this.Shared;
    }

    /**
     * Set <p>是否为租户共享标签（可选，默认false）；true=跨工作空间共享，false=当前工作空间私有</p>
     * @param Shared <p>是否为租户共享标签（可选，默认false）；true=跨工作空间共享，false=当前工作空间私有</p>
     */
    public void setShared(Boolean Shared) {
        this.Shared = Shared;
    }

    public CreateTagsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateTagsRequest(CreateTagsRequest source) {
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.Tags != null) {
            this.Tags = new CreateTagInfo[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new CreateTagInfo(source.Tags[i]);
            }
        }
        if (source.Source != null) {
            this.Source = new String(source.Source);
        }
        if (source.Shared != null) {
            this.Shared = new Boolean(source.Shared);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamSimple(map, prefix + "Source", this.Source);
        this.setParamSimple(map, prefix + "Shared", this.Shared);

    }
}

