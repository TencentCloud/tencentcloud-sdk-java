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

public class RevokeEntityPermissionRsp extends AbstractModel {

    /**
    * 是否全部成功回收
    */
    @SerializedName("AllSuccess")
    @Expose
    private Boolean AllSuccess;

    /**
    * 回收失败的项
    */
    @SerializedName("FailedItems")
    @Expose
    private PermissionFailItem [] FailedItems;

    /**
     * Get 是否全部成功回收 
     * @return AllSuccess 是否全部成功回收
     */
    public Boolean getAllSuccess() {
        return this.AllSuccess;
    }

    /**
     * Set 是否全部成功回收
     * @param AllSuccess 是否全部成功回收
     */
    public void setAllSuccess(Boolean AllSuccess) {
        this.AllSuccess = AllSuccess;
    }

    /**
     * Get 回收失败的项 
     * @return FailedItems 回收失败的项
     */
    public PermissionFailItem [] getFailedItems() {
        return this.FailedItems;
    }

    /**
     * Set 回收失败的项
     * @param FailedItems 回收失败的项
     */
    public void setFailedItems(PermissionFailItem [] FailedItems) {
        this.FailedItems = FailedItems;
    }

    public RevokeEntityPermissionRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RevokeEntityPermissionRsp(RevokeEntityPermissionRsp source) {
        if (source.AllSuccess != null) {
            this.AllSuccess = new Boolean(source.AllSuccess);
        }
        if (source.FailedItems != null) {
            this.FailedItems = new PermissionFailItem[source.FailedItems.length];
            for (int i = 0; i < source.FailedItems.length; i++) {
                this.FailedItems[i] = new PermissionFailItem(source.FailedItems[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AllSuccess", this.AllSuccess);
        this.setParamArrayObj(map, prefix + "FailedItems.", this.FailedItems);

    }
}

