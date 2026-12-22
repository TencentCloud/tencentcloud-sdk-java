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

public class ModifyBillingResourceGroupRequest extends AbstractModel {

    /**
    * <p>资源组id</p>
    */
    @SerializedName("ResourceGroupId")
    @Expose
    private String ResourceGroupId;

    /**
    * <p>资源组名称<br>注意：此字段仅支持英文、数字、下划线 _、短横 -，只能以英文、数字开头，长度为60个字<br>注意：此字段相同地域相同资源组类型下不可同名。</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
    */
    @SerializedName("TiProjectId")
    @Expose
    private String TiProjectId;

    /**
    * <p>资源组类型;<br>枚举值:<br>空: 通用, TRAIN: 训练, INFERENCE: 推理</p>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>资源组标签列表</p>
    */
    @SerializedName("TagSet")
    @Expose
    private Tag [] TagSet;

    /**
     * Get <p>资源组id</p> 
     * @return ResourceGroupId <p>资源组id</p>
     */
    public String getResourceGroupId() {
        return this.ResourceGroupId;
    }

    /**
     * Set <p>资源组id</p>
     * @param ResourceGroupId <p>资源组id</p>
     */
    public void setResourceGroupId(String ResourceGroupId) {
        this.ResourceGroupId = ResourceGroupId;
    }

    /**
     * Get <p>资源组名称<br>注意：此字段仅支持英文、数字、下划线 _、短横 -，只能以英文、数字开头，长度为60个字<br>注意：此字段相同地域相同资源组类型下不可同名。</p> 
     * @return Name <p>资源组名称<br>注意：此字段仅支持英文、数字、下划线 _、短横 -，只能以英文、数字开头，长度为60个字<br>注意：此字段相同地域相同资源组类型下不可同名。</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>资源组名称<br>注意：此字段仅支持英文、数字、下划线 _、短横 -，只能以英文、数字开头，长度为60个字<br>注意：此字段相同地域相同资源组类型下不可同名。</p>
     * @param Name <p>资源组名称<br>注意：此字段仅支持英文、数字、下划线 _、短横 -，只能以英文、数字开头，长度为60个字<br>注意：此字段相同地域相同资源组类型下不可同名。</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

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
     * Get <p>资源组类型;<br>枚举值:<br>空: 通用, TRAIN: 训练, INFERENCE: 推理</p> 
     * @return Type <p>资源组类型;<br>枚举值:<br>空: 通用, TRAIN: 训练, INFERENCE: 推理</p>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>资源组类型;<br>枚举值:<br>空: 通用, TRAIN: 训练, INFERENCE: 推理</p>
     * @param Type <p>资源组类型;<br>枚举值:<br>空: 通用, TRAIN: 训练, INFERENCE: 推理</p>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>资源组标签列表</p> 
     * @return TagSet <p>资源组标签列表</p>
     */
    public Tag [] getTagSet() {
        return this.TagSet;
    }

    /**
     * Set <p>资源组标签列表</p>
     * @param TagSet <p>资源组标签列表</p>
     */
    public void setTagSet(Tag [] TagSet) {
        this.TagSet = TagSet;
    }

    public ModifyBillingResourceGroupRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyBillingResourceGroupRequest(ModifyBillingResourceGroupRequest source) {
        if (source.ResourceGroupId != null) {
            this.ResourceGroupId = new String(source.ResourceGroupId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.TiProjectId != null) {
            this.TiProjectId = new String(source.TiProjectId);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.TagSet != null) {
            this.TagSet = new Tag[source.TagSet.length];
            for (int i = 0; i < source.TagSet.length; i++) {
                this.TagSet[i] = new Tag(source.TagSet[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ResourceGroupId", this.ResourceGroupId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "TiProjectId", this.TiProjectId);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamArrayObj(map, prefix + "TagSet.", this.TagSet);

    }
}

