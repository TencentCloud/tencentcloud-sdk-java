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

public class GrantEntityPermissionRsp extends AbstractModel {

    /**
    * 授权是否全部成功
    */
    @SerializedName("AllSuccess")
    @Expose
    private Boolean AllSuccess;

    /**
    * 授权失败的项
    */
    @SerializedName("FailedItems")
    @Expose
    private PermissionFailItem [] FailedItems;

    /**
     * Get 授权是否全部成功 
     * @return AllSuccess 授权是否全部成功
     */
    public Boolean getAllSuccess() {
        return this.AllSuccess;
    }

    /**
     * Set 授权是否全部成功
     * @param AllSuccess 授权是否全部成功
     */
    public void setAllSuccess(Boolean AllSuccess) {
        this.AllSuccess = AllSuccess;
    }

    /**
     * Get 授权失败的项 
     * @return FailedItems 授权失败的项
     */
    public PermissionFailItem [] getFailedItems() {
        return this.FailedItems;
    }

    /**
     * Set 授权失败的项
     * @param FailedItems 授权失败的项
     */
    public void setFailedItems(PermissionFailItem [] FailedItems) {
        this.FailedItems = FailedItems;
    }

    public GrantEntityPermissionRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public GrantEntityPermissionRsp(GrantEntityPermissionRsp source) {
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

