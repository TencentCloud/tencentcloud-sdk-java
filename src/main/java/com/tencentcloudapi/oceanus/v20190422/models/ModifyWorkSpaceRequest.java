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
package com.tencentcloudapi.oceanus.v20190422.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ModifyWorkSpaceRequest extends AbstractModel {

    /**
    * <p>工作空间 SerialId</p>
    */
    @SerializedName("WorkSpaceId")
    @Expose
    private String WorkSpaceId;

    /**
    * <p>待修改的工作空间名称</p>
    */
    @SerializedName("WorkSpaceName")
    @Expose
    private String WorkSpaceName;

    /**
    * <p>待修改的工作空间备注</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>可替换标签</p>
    */
    @SerializedName("ReplaceTags")
    @Expose
    private Tag [] ReplaceTags;

    /**
    * <p>需删除标签</p>
    */
    @SerializedName("DeleteTags")
    @Expose
    private DeletedTag [] DeleteTags;

    /**
     * Get <p>工作空间 SerialId</p> 
     * @return WorkSpaceId <p>工作空间 SerialId</p>
     */
    public String getWorkSpaceId() {
        return this.WorkSpaceId;
    }

    /**
     * Set <p>工作空间 SerialId</p>
     * @param WorkSpaceId <p>工作空间 SerialId</p>
     */
    public void setWorkSpaceId(String WorkSpaceId) {
        this.WorkSpaceId = WorkSpaceId;
    }

    /**
     * Get <p>待修改的工作空间名称</p> 
     * @return WorkSpaceName <p>待修改的工作空间名称</p>
     */
    public String getWorkSpaceName() {
        return this.WorkSpaceName;
    }

    /**
     * Set <p>待修改的工作空间名称</p>
     * @param WorkSpaceName <p>待修改的工作空间名称</p>
     */
    public void setWorkSpaceName(String WorkSpaceName) {
        this.WorkSpaceName = WorkSpaceName;
    }

    /**
     * Get <p>待修改的工作空间备注</p> 
     * @return Description <p>待修改的工作空间备注</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>待修改的工作空间备注</p>
     * @param Description <p>待修改的工作空间备注</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>可替换标签</p> 
     * @return ReplaceTags <p>可替换标签</p>
     */
    public Tag [] getReplaceTags() {
        return this.ReplaceTags;
    }

    /**
     * Set <p>可替换标签</p>
     * @param ReplaceTags <p>可替换标签</p>
     */
    public void setReplaceTags(Tag [] ReplaceTags) {
        this.ReplaceTags = ReplaceTags;
    }

    /**
     * Get <p>需删除标签</p> 
     * @return DeleteTags <p>需删除标签</p>
     */
    public DeletedTag [] getDeleteTags() {
        return this.DeleteTags;
    }

    /**
     * Set <p>需删除标签</p>
     * @param DeleteTags <p>需删除标签</p>
     */
    public void setDeleteTags(DeletedTag [] DeleteTags) {
        this.DeleteTags = DeleteTags;
    }

    public ModifyWorkSpaceRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyWorkSpaceRequest(ModifyWorkSpaceRequest source) {
        if (source.WorkSpaceId != null) {
            this.WorkSpaceId = new String(source.WorkSpaceId);
        }
        if (source.WorkSpaceName != null) {
            this.WorkSpaceName = new String(source.WorkSpaceName);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.ReplaceTags != null) {
            this.ReplaceTags = new Tag[source.ReplaceTags.length];
            for (int i = 0; i < source.ReplaceTags.length; i++) {
                this.ReplaceTags[i] = new Tag(source.ReplaceTags[i]);
            }
        }
        if (source.DeleteTags != null) {
            this.DeleteTags = new DeletedTag[source.DeleteTags.length];
            for (int i = 0; i < source.DeleteTags.length; i++) {
                this.DeleteTags[i] = new DeletedTag(source.DeleteTags[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "WorkSpaceId", this.WorkSpaceId);
        this.setParamSimple(map, prefix + "WorkSpaceName", this.WorkSpaceName);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamArrayObj(map, prefix + "ReplaceTags.", this.ReplaceTags);
        this.setParamArrayObj(map, prefix + "DeleteTags.", this.DeleteTags);

    }
}

