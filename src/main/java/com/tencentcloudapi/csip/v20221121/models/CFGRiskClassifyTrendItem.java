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

public class CFGRiskClassifyTrendItem extends AbstractModel {

    /**
    * <p>处置分类</p>
    */
    @SerializedName("Classify")
    @Expose
    private String Classify;

    /**
    * <p>分类名称</p>
    */
    @SerializedName("ClassifyName")
    @Expose
    private String ClassifyName;

    /**
    * <p>趋势统计项</p>
    */
    @SerializedName("TrendList")
    @Expose
    private CFGRiskTrendPoint [] TrendList;

    /**
     * Get <p>处置分类</p> 
     * @return Classify <p>处置分类</p>
     */
    public String getClassify() {
        return this.Classify;
    }

    /**
     * Set <p>处置分类</p>
     * @param Classify <p>处置分类</p>
     */
    public void setClassify(String Classify) {
        this.Classify = Classify;
    }

    /**
     * Get <p>分类名称</p> 
     * @return ClassifyName <p>分类名称</p>
     */
    public String getClassifyName() {
        return this.ClassifyName;
    }

    /**
     * Set <p>分类名称</p>
     * @param ClassifyName <p>分类名称</p>
     */
    public void setClassifyName(String ClassifyName) {
        this.ClassifyName = ClassifyName;
    }

    /**
     * Get <p>趋势统计项</p> 
     * @return TrendList <p>趋势统计项</p>
     */
    public CFGRiskTrendPoint [] getTrendList() {
        return this.TrendList;
    }

    /**
     * Set <p>趋势统计项</p>
     * @param TrendList <p>趋势统计项</p>
     */
    public void setTrendList(CFGRiskTrendPoint [] TrendList) {
        this.TrendList = TrendList;
    }

    public CFGRiskClassifyTrendItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CFGRiskClassifyTrendItem(CFGRiskClassifyTrendItem source) {
        if (source.Classify != null) {
            this.Classify = new String(source.Classify);
        }
        if (source.ClassifyName != null) {
            this.ClassifyName = new String(source.ClassifyName);
        }
        if (source.TrendList != null) {
            this.TrendList = new CFGRiskTrendPoint[source.TrendList.length];
            for (int i = 0; i < source.TrendList.length; i++) {
                this.TrendList[i] = new CFGRiskTrendPoint(source.TrendList[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Classify", this.Classify);
        this.setParamSimple(map, prefix + "ClassifyName", this.ClassifyName);
        this.setParamArrayObj(map, prefix + "TrendList.", this.TrendList);

    }
}

