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

public class WarmupConfig extends AbstractModel {

    /**
    * 预热时长（秒）
    */
    @SerializedName("WarmupDurationInSeconds")
    @Expose
    private Long WarmupDurationInSeconds;

    /**
    * 预热并发数
    */
    @SerializedName("WarmupConcurrency")
    @Expose
    private Long WarmupConcurrency;

    /**
    * 预热数据集
    */
    @SerializedName("WarmupDataset")
    @Expose
    private WarmupDataset WarmupDataset;

    /**
     * Get 预热时长（秒） 
     * @return WarmupDurationInSeconds 预热时长（秒）
     */
    public Long getWarmupDurationInSeconds() {
        return this.WarmupDurationInSeconds;
    }

    /**
     * Set 预热时长（秒）
     * @param WarmupDurationInSeconds 预热时长（秒）
     */
    public void setWarmupDurationInSeconds(Long WarmupDurationInSeconds) {
        this.WarmupDurationInSeconds = WarmupDurationInSeconds;
    }

    /**
     * Get 预热并发数 
     * @return WarmupConcurrency 预热并发数
     */
    public Long getWarmupConcurrency() {
        return this.WarmupConcurrency;
    }

    /**
     * Set 预热并发数
     * @param WarmupConcurrency 预热并发数
     */
    public void setWarmupConcurrency(Long WarmupConcurrency) {
        this.WarmupConcurrency = WarmupConcurrency;
    }

    /**
     * Get 预热数据集 
     * @return WarmupDataset 预热数据集
     */
    public WarmupDataset getWarmupDataset() {
        return this.WarmupDataset;
    }

    /**
     * Set 预热数据集
     * @param WarmupDataset 预热数据集
     */
    public void setWarmupDataset(WarmupDataset WarmupDataset) {
        this.WarmupDataset = WarmupDataset;
    }

    public WarmupConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public WarmupConfig(WarmupConfig source) {
        if (source.WarmupDurationInSeconds != null) {
            this.WarmupDurationInSeconds = new Long(source.WarmupDurationInSeconds);
        }
        if (source.WarmupConcurrency != null) {
            this.WarmupConcurrency = new Long(source.WarmupConcurrency);
        }
        if (source.WarmupDataset != null) {
            this.WarmupDataset = new WarmupDataset(source.WarmupDataset);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "WarmupDurationInSeconds", this.WarmupDurationInSeconds);
        this.setParamSimple(map, prefix + "WarmupConcurrency", this.WarmupConcurrency);
        this.setParamObj(map, prefix + "WarmupDataset.", this.WarmupDataset);

    }
}

