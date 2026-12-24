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

public class CLSRegionGroupInfo extends AbstractModel {

    /**
    * <p>地区组名</p>
    */
    @SerializedName("Group")
    @Expose
    private String Group;

    /**
    * <p>地域信息</p>
    */
    @SerializedName("StoreRegions")
    @Expose
    private CLSRegionInfo [] StoreRegions;

    /**
     * Get <p>地区组名</p> 
     * @return Group <p>地区组名</p>
     */
    public String getGroup() {
        return this.Group;
    }

    /**
     * Set <p>地区组名</p>
     * @param Group <p>地区组名</p>
     */
    public void setGroup(String Group) {
        this.Group = Group;
    }

    /**
     * Get <p>地域信息</p> 
     * @return StoreRegions <p>地域信息</p>
     */
    public CLSRegionInfo [] getStoreRegions() {
        return this.StoreRegions;
    }

    /**
     * Set <p>地域信息</p>
     * @param StoreRegions <p>地域信息</p>
     */
    public void setStoreRegions(CLSRegionInfo [] StoreRegions) {
        this.StoreRegions = StoreRegions;
    }

    public CLSRegionGroupInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CLSRegionGroupInfo(CLSRegionGroupInfo source) {
        if (source.Group != null) {
            this.Group = new String(source.Group);
        }
        if (source.StoreRegions != null) {
            this.StoreRegions = new CLSRegionInfo[source.StoreRegions.length];
            for (int i = 0; i < source.StoreRegions.length; i++) {
                this.StoreRegions[i] = new CLSRegionInfo(source.StoreRegions[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Group", this.Group);
        this.setParamArrayObj(map, prefix + "StoreRegions.", this.StoreRegions);

    }
}

