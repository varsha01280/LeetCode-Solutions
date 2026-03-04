import pandas as pd

def combine_two_tables(person: pd.DataFrame, address: pd.DataFrame) -> pd.DataFrame:
    merge_fd=person.merge(address,on='personId',how='left')
    merge_fd = merge_fd[['firstName', 'lastName', 'city', 'state']]
    return merge_fd
