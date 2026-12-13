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

public class CaptchaOperDataTryTimesUnit extends AbstractModel {

    /**
    * <p>时间</p>
    */
    @SerializedName("DateKey")
    @Expose
    private String DateKey;

    /**
    * <p>平均尝试次数</p>
    */
    @SerializedName("CntPerPass")
    @Expose
    private Float [] CntPerPass;

    /**
    * <p>market平均尝试次数</p>
    */
    @SerializedName("MarketCntPerPass")
    @Expose
    private Float MarketCntPerPass;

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
     * Get <p>平均尝试次数</p> 
     * @return CntPerPass <p>平均尝试次数</p>
     */
    public Float [] getCntPerPass() {
        return this.CntPerPass;
    }

    /**
     * Set <p>平均尝试次数</p>
     * @param CntPerPass <p>平均尝试次数</p>
     */
    public void setCntPerPass(Float [] CntPerPass) {
        this.CntPerPass = CntPerPass;
    }

    /**
     * Get <p>market平均尝试次数</p> 
     * @return MarketCntPerPass <p>market平均尝试次数</p>
     */
    public Float getMarketCntPerPass() {
        return this.MarketCntPerPass;
    }

    /**
     * Set <p>market平均尝试次数</p>
     * @param MarketCntPerPass <p>market平均尝试次数</p>
     */
    public void setMarketCntPerPass(Float MarketCntPerPass) {
        this.MarketCntPerPass = MarketCntPerPass;
    }

    public CaptchaOperDataTryTimesUnit() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CaptchaOperDataTryTimesUnit(CaptchaOperDataTryTimesUnit source) {
        if (source.DateKey != null) {
            this.DateKey = new String(source.DateKey);
        }
        if (source.CntPerPass != null) {
            this.CntPerPass = new Float[source.CntPerPass.length];
            for (int i = 0; i < source.CntPerPass.length; i++) {
                this.CntPerPass[i] = new Float(source.CntPerPass[i]);
            }
        }
        if (source.MarketCntPerPass != null) {
            this.MarketCntPerPass = new Float(source.MarketCntPerPass);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "DateKey", this.DateKey);
        this.setParamArraySimple(map, prefix + "CntPerPass.", this.CntPerPass);
        this.setParamSimple(map, prefix + "MarketCntPerPass", this.MarketCntPerPass);

    }
}

