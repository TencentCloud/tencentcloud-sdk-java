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

public class LogAnalysisDeliveryCategory extends AbstractModel {

    /**
    * <p>产品名称</p>
    */
    @SerializedName("Product")
    @Expose
    private String Product;

    /**
    * <p>日志分类</p>
    */
    @SerializedName("LogCategory")
    @Expose
    private String LogCategory;

    /**
    * <p>分类级投递开关 0关闭 1开启</p>
    */
    @SerializedName("Switch")
    @Expose
    private Long Switch;

    /**
    * <p>分类级聚合投递状态，只读字段，写入时忽略。0未配置 1正常 2异常 4已关闭</p>
    */
    @SerializedName("DeliveryStatus")
    @Expose
    private Long DeliveryStatus;

    /**
    * <p>该分类下的全部投递规则组。请求即完整集合：库里存在而本次未提交的规则组会被删除</p>
    */
    @SerializedName("RuleGroups")
    @Expose
    private LogAnalysisDeliveryRuleGroup [] RuleGroups;

    /**
     * Get <p>产品名称</p> 
     * @return Product <p>产品名称</p>
     */
    public String getProduct() {
        return this.Product;
    }

    /**
     * Set <p>产品名称</p>
     * @param Product <p>产品名称</p>
     */
    public void setProduct(String Product) {
        this.Product = Product;
    }

    /**
     * Get <p>日志分类</p> 
     * @return LogCategory <p>日志分类</p>
     */
    public String getLogCategory() {
        return this.LogCategory;
    }

    /**
     * Set <p>日志分类</p>
     * @param LogCategory <p>日志分类</p>
     */
    public void setLogCategory(String LogCategory) {
        this.LogCategory = LogCategory;
    }

    /**
     * Get <p>分类级投递开关 0关闭 1开启</p> 
     * @return Switch <p>分类级投递开关 0关闭 1开启</p>
     */
    public Long getSwitch() {
        return this.Switch;
    }

    /**
     * Set <p>分类级投递开关 0关闭 1开启</p>
     * @param Switch <p>分类级投递开关 0关闭 1开启</p>
     */
    public void setSwitch(Long Switch) {
        this.Switch = Switch;
    }

    /**
     * Get <p>分类级聚合投递状态，只读字段，写入时忽略。0未配置 1正常 2异常 4已关闭</p> 
     * @return DeliveryStatus <p>分类级聚合投递状态，只读字段，写入时忽略。0未配置 1正常 2异常 4已关闭</p>
     */
    public Long getDeliveryStatus() {
        return this.DeliveryStatus;
    }

    /**
     * Set <p>分类级聚合投递状态，只读字段，写入时忽略。0未配置 1正常 2异常 4已关闭</p>
     * @param DeliveryStatus <p>分类级聚合投递状态，只读字段，写入时忽略。0未配置 1正常 2异常 4已关闭</p>
     */
    public void setDeliveryStatus(Long DeliveryStatus) {
        this.DeliveryStatus = DeliveryStatus;
    }

    /**
     * Get <p>该分类下的全部投递规则组。请求即完整集合：库里存在而本次未提交的规则组会被删除</p> 
     * @return RuleGroups <p>该分类下的全部投递规则组。请求即完整集合：库里存在而本次未提交的规则组会被删除</p>
     */
    public LogAnalysisDeliveryRuleGroup [] getRuleGroups() {
        return this.RuleGroups;
    }

    /**
     * Set <p>该分类下的全部投递规则组。请求即完整集合：库里存在而本次未提交的规则组会被删除</p>
     * @param RuleGroups <p>该分类下的全部投递规则组。请求即完整集合：库里存在而本次未提交的规则组会被删除</p>
     */
    public void setRuleGroups(LogAnalysisDeliveryRuleGroup [] RuleGroups) {
        this.RuleGroups = RuleGroups;
    }

    public LogAnalysisDeliveryCategory() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public LogAnalysisDeliveryCategory(LogAnalysisDeliveryCategory source) {
        if (source.Product != null) {
            this.Product = new String(source.Product);
        }
        if (source.LogCategory != null) {
            this.LogCategory = new String(source.LogCategory);
        }
        if (source.Switch != null) {
            this.Switch = new Long(source.Switch);
        }
        if (source.DeliveryStatus != null) {
            this.DeliveryStatus = new Long(source.DeliveryStatus);
        }
        if (source.RuleGroups != null) {
            this.RuleGroups = new LogAnalysisDeliveryRuleGroup[source.RuleGroups.length];
            for (int i = 0; i < source.RuleGroups.length; i++) {
                this.RuleGroups[i] = new LogAnalysisDeliveryRuleGroup(source.RuleGroups[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Product", this.Product);
        this.setParamSimple(map, prefix + "LogCategory", this.LogCategory);
        this.setParamSimple(map, prefix + "Switch", this.Switch);
        this.setParamSimple(map, prefix + "DeliveryStatus", this.DeliveryStatus);
        this.setParamArrayObj(map, prefix + "RuleGroups.", this.RuleGroups);

    }
}

