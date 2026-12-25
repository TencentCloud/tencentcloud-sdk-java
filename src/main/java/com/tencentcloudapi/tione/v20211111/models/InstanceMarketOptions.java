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

public class InstanceMarketOptions extends AbstractModel {

    /**
    * 竞价市场选项
    */
    @SerializedName("SpotOptions")
    @Expose
    private SpotOptions SpotOptions;

    /**
    * 市场类型
    */
    @SerializedName("MarketType")
    @Expose
    private String MarketType;

    /**
     * Get 竞价市场选项 
     * @return SpotOptions 竞价市场选项
     */
    public SpotOptions getSpotOptions() {
        return this.SpotOptions;
    }

    /**
     * Set 竞价市场选项
     * @param SpotOptions 竞价市场选项
     */
    public void setSpotOptions(SpotOptions SpotOptions) {
        this.SpotOptions = SpotOptions;
    }

    /**
     * Get 市场类型 
     * @return MarketType 市场类型
     */
    public String getMarketType() {
        return this.MarketType;
    }

    /**
     * Set 市场类型
     * @param MarketType 市场类型
     */
    public void setMarketType(String MarketType) {
        this.MarketType = MarketType;
    }

    public InstanceMarketOptions() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public InstanceMarketOptions(InstanceMarketOptions source) {
        if (source.SpotOptions != null) {
            this.SpotOptions = new SpotOptions(source.SpotOptions);
        }
        if (source.MarketType != null) {
            this.MarketType = new String(source.MarketType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "SpotOptions.", this.SpotOptions);
        this.setParamSimple(map, prefix + "MarketType", this.MarketType);

    }
}

