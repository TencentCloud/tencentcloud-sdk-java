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
package com.tencentcloudapi.captcha.v20190722.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CaptchaOperDataLoadTimeUnit extends AbstractModel {

    /**
    * <p>时间</p>
    */
    @SerializedName("DateKey")
    @Expose
    private String DateKey;

    /**
    * <p>Market加载时间</p><p>单位：毫秒</p>
    */
    @SerializedName("MarketLoadTime")
    @Expose
    private Float MarketLoadTime;

    /**
    * <p>AppId加载时间</p><p>单位：毫秒</p>
    */
    @SerializedName("AppIdLoadTime")
    @Expose
    private Float AppIdLoadTime;

    /**
     * Get <p>时间</p> 
     * @return DateKey <p>时间</p>
     */
    public String getDateKey() {
        return this.DateKey;
    }

    /**
     * Set <p>时间</p>
     * @param DateKey <p>时间</p>
     */
    public void setDateKey(String DateKey) {
        this.DateKey = DateKey;
    }

    /**
     * Get <p>Market加载时间</p><p>单位：毫秒</p> 
     * @return MarketLoadTime <p>Market加载时间</p><p>单位：毫秒</p>
     */
    public Float getMarketLoadTime() {
        return this.MarketLoadTime;
    }

    /**
     * Set <p>Market加载时间</p><p>单位：毫秒</p>
     * @param MarketLoadTime <p>Market加载时间</p><p>单位：毫秒</p>
     */
    public void setMarketLoadTime(Float MarketLoadTime) {
        this.MarketLoadTime = MarketLoadTime;
    }

    /**
     * Get <p>AppId加载时间</p><p>单位：毫秒</p> 
     * @return AppIdLoadTime <p>AppId加载时间</p><p>单位：毫秒</p>
     */
    public Float getAppIdLoadTime() {
        return this.AppIdLoadTime;
    }

    /**
     * Set <p>AppId加载时间</p><p>单位：毫秒</p>
     * @param AppIdLoadTime <p>AppId加载时间</p><p>单位：毫秒</p>
     */
    public void setAppIdLoadTime(Float AppIdLoadTime) {
        this.AppIdLoadTime = AppIdLoadTime;
    }

    public CaptchaOperDataLoadTimeUnit() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CaptchaOperDataLoadTimeUnit(CaptchaOperDataLoadTimeUnit source) {
        if (source.DateKey != null) {
            this.DateKey = new String(source.DateKey);
        }
        if (source.MarketLoadTime != null) {
            this.MarketLoadTime = new Float(source.MarketLoadTime);
        }
        if (source.AppIdLoadTime != null) {
            this.AppIdLoadTime = new Float(source.AppIdLoadTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "DateKey", this.DateKey);
        this.setParamSimple(map, prefix + "MarketLoadTime", this.MarketLoadTime);
        this.setParamSimple(map, prefix + "AppIdLoadTime", this.AppIdLoadTime);

    }
}

