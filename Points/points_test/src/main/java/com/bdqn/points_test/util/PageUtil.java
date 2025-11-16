package com.bdqn.points_test.util;

public class PageUtil {
    private int sumPages=0;  //总页数
    private int sumRecording; //总记录数
    private int pageSize=5; //页面大小
    private int currentPage=1; //当前页数


    //获取总页数的方法
    public int getPages(){
        if (sumRecording%pageSize==0){
            this.sumPages=sumRecording/pageSize;
        }else {
            this.sumPages=sumRecording/pageSize+1;
        }
        return sumPages;
    }
    //上一页方法
    public int getPrevious(){
        if (currentPage==1){
            return this.currentPage;
        }else {
            return currentPage-1;
        }
    }
    //下一页方法
    public int getNext(){
        if (currentPage==this.getSumPages()){
            return this.currentPage;
        }else {
            return currentPage+1;
        }
    }
    public int getSumPages() {
        return sumPages;
    }

    public void setSumPages(int sumPages) {
        this.sumPages = sumPages;
    }

    public int getSumRecording() {
        return sumRecording;
    }

    public void setSumRecording(int sumRecording) {
        this.sumRecording = sumRecording;
    }

    public int getPageSize() {
        return pageSize;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public int getCurrentPage() {
        return currentPage;
    }

    public void setCurrentPage(int currentPage) {
        this.currentPage = currentPage;
    }
}
