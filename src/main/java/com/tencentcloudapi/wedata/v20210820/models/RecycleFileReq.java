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
package com.tencentcloudapi.wedata.v20210820.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class RecycleFileReq extends AbstractModel {

    /**
    * 文件id
    */
    @SerializedName("ItemId")
    @Expose
    private String ItemId;

    /**
    * 文件名
    */
    @SerializedName("ItemName")
    @Expose
    private String ItemName;

    /**
    * 文件类型
    */
    @SerializedName("ItemType")
    @Expose
    private String ItemType;

    /**
    * 业务来源类型
    */
    @SerializedName("SourceType")
    @Expose
    private String SourceType;

    /**
    * 工作空间id
    */
    @SerializedName("CodeStudioWorkspaceId")
    @Expose
    private String CodeStudioWorkspaceId;

    /**
    * 权限范围
    */
    @SerializedName("AccessScope")
    @Expose
    private String AccessScope;

    /**
    * 父目录ID
    */
    @SerializedName("ParentFolderId")
    @Expose
    private String ParentFolderId;

    /**
    * 回收站中的路径
    */
    @SerializedName("TrashPath")
    @Expose
    private String TrashPath;

    /**
    * 恢复：目标文件夹来源类型
    */
    @SerializedName("TargetSourceType")
    @Expose
    private String TargetSourceType;

    /**
     * Get 文件id 
     * @return ItemId 文件id
     */
    public String getItemId() {
        return this.ItemId;
    }

    /**
     * Set 文件id
     * @param ItemId 文件id
     */
    public void setItemId(String ItemId) {
        this.ItemId = ItemId;
    }

    /**
     * Get 文件名 
     * @return ItemName 文件名
     */
    public String getItemName() {
        return this.ItemName;
    }

    /**
     * Set 文件名
     * @param ItemName 文件名
     */
    public void setItemName(String ItemName) {
        this.ItemName = ItemName;
    }

    /**
     * Get 文件类型 
     * @return ItemType 文件类型
     */
    public String getItemType() {
        return this.ItemType;
    }

    /**
     * Set 文件类型
     * @param ItemType 文件类型
     */
    public void setItemType(String ItemType) {
        this.ItemType = ItemType;
    }

    /**
     * Get 业务来源类型 
     * @return SourceType 业务来源类型
     */
    public String getSourceType() {
        return this.SourceType;
    }

    /**
     * Set 业务来源类型
     * @param SourceType 业务来源类型
     */
    public void setSourceType(String SourceType) {
        this.SourceType = SourceType;
    }

    /**
     * Get 工作空间id 
     * @return CodeStudioWorkspaceId 工作空间id
     */
    public String getCodeStudioWorkspaceId() {
        return this.CodeStudioWorkspaceId;
    }

    /**
     * Set 工作空间id
     * @param CodeStudioWorkspaceId 工作空间id
     */
    public void setCodeStudioWorkspaceId(String CodeStudioWorkspaceId) {
        this.CodeStudioWorkspaceId = CodeStudioWorkspaceId;
    }

    /**
     * Get 权限范围 
     * @return AccessScope 权限范围
     */
    public String getAccessScope() {
        return this.AccessScope;
    }

    /**
     * Set 权限范围
     * @param AccessScope 权限范围
     */
    public void setAccessScope(String AccessScope) {
        this.AccessScope = AccessScope;
    }

    /**
     * Get 父目录ID 
     * @return ParentFolderId 父目录ID
     */
    public String getParentFolderId() {
        return this.ParentFolderId;
    }

    /**
     * Set 父目录ID
     * @param ParentFolderId 父目录ID
     */
    public void setParentFolderId(String ParentFolderId) {
        this.ParentFolderId = ParentFolderId;
    }

    /**
     * Get 回收站中的路径 
     * @return TrashPath 回收站中的路径
     */
    public String getTrashPath() {
        return this.TrashPath;
    }

    /**
     * Set 回收站中的路径
     * @param TrashPath 回收站中的路径
     */
    public void setTrashPath(String TrashPath) {
        this.TrashPath = TrashPath;
    }

    /**
     * Get 恢复：目标文件夹来源类型 
     * @return TargetSourceType 恢复：目标文件夹来源类型
     */
    public String getTargetSourceType() {
        return this.TargetSourceType;
    }

    /**
     * Set 恢复：目标文件夹来源类型
     * @param TargetSourceType 恢复：目标文件夹来源类型
     */
    public void setTargetSourceType(String TargetSourceType) {
        this.TargetSourceType = TargetSourceType;
    }

    public RecycleFileReq() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RecycleFileReq(RecycleFileReq source) {
        if (source.ItemId != null) {
            this.ItemId = new String(source.ItemId);
        }
        if (source.ItemName != null) {
            this.ItemName = new String(source.ItemName);
        }
        if (source.ItemType != null) {
            this.ItemType = new String(source.ItemType);
        }
        if (source.SourceType != null) {
            this.SourceType = new String(source.SourceType);
        }
        if (source.CodeStudioWorkspaceId != null) {
            this.CodeStudioWorkspaceId = new String(source.CodeStudioWorkspaceId);
        }
        if (source.AccessScope != null) {
            this.AccessScope = new String(source.AccessScope);
        }
        if (source.ParentFolderId != null) {
            this.ParentFolderId = new String(source.ParentFolderId);
        }
        if (source.TrashPath != null) {
            this.TrashPath = new String(source.TrashPath);
        }
        if (source.TargetSourceType != null) {
            this.TargetSourceType = new String(source.TargetSourceType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ItemId", this.ItemId);
        this.setParamSimple(map, prefix + "ItemName", this.ItemName);
        this.setParamSimple(map, prefix + "ItemType", this.ItemType);
        this.setParamSimple(map, prefix + "SourceType", this.SourceType);
        this.setParamSimple(map, prefix + "CodeStudioWorkspaceId", this.CodeStudioWorkspaceId);
        this.setParamSimple(map, prefix + "AccessScope", this.AccessScope);
        this.setParamSimple(map, prefix + "ParentFolderId", this.ParentFolderId);
        this.setParamSimple(map, prefix + "TrashPath", this.TrashPath);
        this.setParamSimple(map, prefix + "TargetSourceType", this.TargetSourceType);

    }
}

