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

public class CreateResourceRequest extends AbstractModel {

    /**
    * <p>资源位置</p>
    */
    @SerializedName("ResourceLoc")
    @Expose
    private ResourceLoc ResourceLoc;

    /**
    * <p>资源类型。目前只支持 JAR，取值为 1</p>
    */
    @SerializedName("ResourceType")
    @Expose
    private Long ResourceType;

    /**
    * <p>资源描述</p>
    */
    @SerializedName("Remark")
    @Expose
    private String Remark;

    /**
    * <p>资源名称</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>资源版本描述</p>
    */
    @SerializedName("ResourceConfigRemark")
    @Expose
    private String ResourceConfigRemark;

    /**
    * <p>目录ID</p>
    */
    @SerializedName("FolderId")
    @Expose
    private String FolderId;

    /**
    * <p>工作空间 SerialId</p>
    */
    @SerializedName("WorkSpaceId")
    @Expose
    private String WorkSpaceId;

    /**
     * Get <p>资源位置</p> 
     * @return ResourceLoc <p>资源位置</p>
     */
    public ResourceLoc getResourceLoc() {
        return this.ResourceLoc;
    }

    /**
     * Set <p>资源位置</p>
     * @param ResourceLoc <p>资源位置</p>
     */
    public void setResourceLoc(ResourceLoc ResourceLoc) {
        this.ResourceLoc = ResourceLoc;
    }

    /**
     * Get <p>资源类型。目前只支持 JAR，取值为 1</p> 
     * @return ResourceType <p>资源类型。目前只支持 JAR，取值为 1</p>
     */
    public Long getResourceType() {
        return this.ResourceType;
    }

    /**
     * Set <p>资源类型。目前只支持 JAR，取值为 1</p>
     * @param ResourceType <p>资源类型。目前只支持 JAR，取值为 1</p>
     */
    public void setResourceType(Long ResourceType) {
        this.ResourceType = ResourceType;
    }

    /**
     * Get <p>资源描述</p> 
     * @return Remark <p>资源描述</p>
     */
    public String getRemark() {
        return this.Remark;
    }

    /**
     * Set <p>资源描述</p>
     * @param Remark <p>资源描述</p>
     */
    public void setRemark(String Remark) {
        this.Remark = Remark;
    }

    /**
     * Get <p>资源名称</p> 
     * @return Name <p>资源名称</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>资源名称</p>
     * @param Name <p>资源名称</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>资源版本描述</p> 
     * @return ResourceConfigRemark <p>资源版本描述</p>
     */
    public String getResourceConfigRemark() {
        return this.ResourceConfigRemark;
    }

    /**
     * Set <p>资源版本描述</p>
     * @param ResourceConfigRemark <p>资源版本描述</p>
     */
    public void setResourceConfigRemark(String ResourceConfigRemark) {
        this.ResourceConfigRemark = ResourceConfigRemark;
    }

    /**
     * Get <p>目录ID</p> 
     * @return FolderId <p>目录ID</p>
     */
    public String getFolderId() {
        return this.FolderId;
    }

    /**
     * Set <p>目录ID</p>
     * @param FolderId <p>目录ID</p>
     */
    public void setFolderId(String FolderId) {
        this.FolderId = FolderId;
    }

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

    public CreateResourceRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateResourceRequest(CreateResourceRequest source) {
        if (source.ResourceLoc != null) {
            this.ResourceLoc = new ResourceLoc(source.ResourceLoc);
        }
        if (source.ResourceType != null) {
            this.ResourceType = new Long(source.ResourceType);
        }
        if (source.Remark != null) {
            this.Remark = new String(source.Remark);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.ResourceConfigRemark != null) {
            this.ResourceConfigRemark = new String(source.ResourceConfigRemark);
        }
        if (source.FolderId != null) {
            this.FolderId = new String(source.FolderId);
        }
        if (source.WorkSpaceId != null) {
            this.WorkSpaceId = new String(source.WorkSpaceId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "ResourceLoc.", this.ResourceLoc);
        this.setParamSimple(map, prefix + "ResourceType", this.ResourceType);
        this.setParamSimple(map, prefix + "Remark", this.Remark);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "ResourceConfigRemark", this.ResourceConfigRemark);
        this.setParamSimple(map, prefix + "FolderId", this.FolderId);
        this.setParamSimple(map, prefix + "WorkSpaceId", this.WorkSpaceId);

    }
}

