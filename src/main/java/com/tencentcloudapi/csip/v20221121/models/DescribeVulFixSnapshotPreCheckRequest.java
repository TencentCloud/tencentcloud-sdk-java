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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeVulFixSnapshotPreCheckRequest extends AbstractModel {

    /**
    * <p>修复项列表，用于确定本次实际选择的主机范围<br>入参限制：最多100项，总实例数不超过5000</p>
    */
    @SerializedName("FixItems")
    @Expose
    private VulFixItem [] FixItems;

    /**
    * <p>集团账号的成员id</p>
    */
    @SerializedName("MemberId")
    @Expose
    private String [] MemberId;

    /**
     * Get <p>修复项列表，用于确定本次实际选择的主机范围<br>入参限制：最多100项，总实例数不超过5000</p> 
     * @return FixItems <p>修复项列表，用于确定本次实际选择的主机范围<br>入参限制：最多100项，总实例数不超过5000</p>
     */
    public VulFixItem [] getFixItems() {
        return this.FixItems;
    }

    /**
     * Set <p>修复项列表，用于确定本次实际选择的主机范围<br>入参限制：最多100项，总实例数不超过5000</p>
     * @param FixItems <p>修复项列表，用于确定本次实际选择的主机范围<br>入参限制：最多100项，总实例数不超过5000</p>
     */
    public void setFixItems(VulFixItem [] FixItems) {
        this.FixItems = FixItems;
    }

    /**
     * Get <p>集团账号的成员id</p> 
     * @return MemberId <p>集团账号的成员id</p>
     */
    public String [] getMemberId() {
        return this.MemberId;
    }

    /**
     * Set <p>集团账号的成员id</p>
     * @param MemberId <p>集团账号的成员id</p>
     */
    public void setMemberId(String [] MemberId) {
        this.MemberId = MemberId;
    }

    public DescribeVulFixSnapshotPreCheckRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeVulFixSnapshotPreCheckRequest(DescribeVulFixSnapshotPreCheckRequest source) {
        if (source.FixItems != null) {
            this.FixItems = new VulFixItem[source.FixItems.length];
            for (int i = 0; i < source.FixItems.length; i++) {
                this.FixItems[i] = new VulFixItem(source.FixItems[i]);
            }
        }
        if (source.MemberId != null) {
            this.MemberId = new String[source.MemberId.length];
            for (int i = 0; i < source.MemberId.length; i++) {
                this.MemberId[i] = new String(source.MemberId[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "FixItems.", this.FixItems);
        this.setParamArraySimple(map, prefix + "MemberId.", this.MemberId);

    }
}

