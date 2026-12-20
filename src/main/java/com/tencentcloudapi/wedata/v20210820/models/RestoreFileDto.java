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

public class RestoreFileDto extends AbstractModel {

    /**
    * 文件/文件夹ID
    */
    @SerializedName("ItemId")
    @Expose
    private String ItemId;

    /**
    * 是否恢复成功
    */
    @SerializedName("Success")
    @Expose
    private Boolean Success;

    /**
    * 父文件夹是否存在
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ParentExist")
    @Expose
    private Boolean ParentExist;

    /**
    * 是否有权限修改父目录
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("HasPermission")
    @Expose
    private Boolean HasPermission;

    /**
    * 文件名是否唯一
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("NameUnique")
    @Expose
    private Boolean NameUnique;

    /**
     * Get 文件/文件夹ID 
     * @return ItemId 文件/文件夹ID
     */
    public String getItemId() {
        return this.ItemId;
    }

    /**
     * Set 文件/文件夹ID
     * @param ItemId 文件/文件夹ID
     */
    public void setItemId(String ItemId) {
        this.ItemId = ItemId;
    }

    /**
     * Get 是否恢复成功 
     * @return Success 是否恢复成功
     */
    public Boolean getSuccess() {
        return this.Success;
    }

    /**
     * Set 是否恢复成功
     * @param Success 是否恢复成功
     */
    public void setSuccess(Boolean Success) {
        this.Success = Success;
    }

    /**
     * Get 父文件夹是否存在
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ParentExist 父文件夹是否存在
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getParentExist() {
        return this.ParentExist;
    }

    /**
     * Set 父文件夹是否存在
注意：此字段可能返回 null，表示取不到有效值。
     * @param ParentExist 父文件夹是否存在
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setParentExist(Boolean ParentExist) {
        this.ParentExist = ParentExist;
    }

    /**
     * Get 是否有权限修改父目录
注意：此字段可能返回 null，表示取不到有效值。 
     * @return HasPermission 是否有权限修改父目录
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getHasPermission() {
        return this.HasPermission;
    }

    /**
     * Set 是否有权限修改父目录
注意：此字段可能返回 null，表示取不到有效值。
     * @param HasPermission 是否有权限修改父目录
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setHasPermission(Boolean HasPermission) {
        this.HasPermission = HasPermission;
    }

    /**
     * Get 文件名是否唯一
注意：此字段可能返回 null，表示取不到有效值。 
     * @return NameUnique 文件名是否唯一
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getNameUnique() {
        return this.NameUnique;
    }

    /**
     * Set 文件名是否唯一
注意：此字段可能返回 null，表示取不到有效值。
     * @param NameUnique 文件名是否唯一
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setNameUnique(Boolean NameUnique) {
        this.NameUnique = NameUnique;
    }

    public RestoreFileDto() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RestoreFileDto(RestoreFileDto source) {
        if (source.ItemId != null) {
            this.ItemId = new String(source.ItemId);
        }
        if (source.Success != null) {
            this.Success = new Boolean(source.Success);
        }
        if (source.ParentExist != null) {
            this.ParentExist = new Boolean(source.ParentExist);
        }
        if (source.HasPermission != null) {
            this.HasPermission = new Boolean(source.HasPermission);
        }
        if (source.NameUnique != null) {
            this.NameUnique = new Boolean(source.NameUnique);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ItemId", this.ItemId);
        this.setParamSimple(map, prefix + "Success", this.Success);
        this.setParamSimple(map, prefix + "ParentExist", this.ParentExist);
        this.setParamSimple(map, prefix + "HasPermission", this.HasPermission);
        this.setParamSimple(map, prefix + "NameUnique", this.NameUnique);

    }
}

