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

public class ListEntityTypeMetasRequest extends AbstractModel {

    /**
    * <p>工作空间ID</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>场景类型</p><p>枚举值：</p><ul><li>0： 未指定（默认，返回空）</li><li>1： 文件系统场景</li><li>2： 最近使用场景</li><li>3： 搜索场景</li><li>4： 收藏场景</li></ul>
    */
    @SerializedName("SceneType")
    @Expose
    private Long SceneType;

    /**
     * Get <p>工作空间ID</p> 
     * @return WorkspaceId <p>工作空间ID</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>工作空间ID</p>
     * @param WorkspaceId <p>工作空间ID</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get <p>场景类型</p><p>枚举值：</p><ul><li>0： 未指定（默认，返回空）</li><li>1： 文件系统场景</li><li>2： 最近使用场景</li><li>3： 搜索场景</li><li>4： 收藏场景</li></ul> 
     * @return SceneType <p>场景类型</p><p>枚举值：</p><ul><li>0： 未指定（默认，返回空）</li><li>1： 文件系统场景</li><li>2： 最近使用场景</li><li>3： 搜索场景</li><li>4： 收藏场景</li></ul>
     */
    public Long getSceneType() {
        return this.SceneType;
    }

    /**
     * Set <p>场景类型</p><p>枚举值：</p><ul><li>0： 未指定（默认，返回空）</li><li>1： 文件系统场景</li><li>2： 最近使用场景</li><li>3： 搜索场景</li><li>4： 收藏场景</li></ul>
     * @param SceneType <p>场景类型</p><p>枚举值：</p><ul><li>0： 未指定（默认，返回空）</li><li>1： 文件系统场景</li><li>2： 最近使用场景</li><li>3： 搜索场景</li><li>4： 收藏场景</li></ul>
     */
    public void setSceneType(Long SceneType) {
        this.SceneType = SceneType;
    }

    public ListEntityTypeMetasRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ListEntityTypeMetasRequest(ListEntityTypeMetasRequest source) {
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.SceneType != null) {
            this.SceneType = new Long(source.SceneType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamSimple(map, prefix + "SceneType", this.SceneType);

    }
}

